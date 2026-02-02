package com.kingdee.eas.custom.commonutil.utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import com.kingdee.bos.BOSException;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.jdbc.rowset.IRowSet;

import java.io.FileOutputStream;
import java.sql.*;
import java.util.concurrent.*;

public class LargeDataExporterByThread {

    // 线程池配置（JDK 1.6需显式指定泛型类型）
    private final ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    // 阻塞队列（容量为10，防止内存溢出）
    private final BlockingQueue<DataPage> dataQueue = new LinkedBlockingQueue<DataPage>(10);
    private static final int PAGE_SIZE = 5000; // 分页大小
    private static final DataPage END_MARKER = new DataPage(-1, null); // 结束标记

    // 数据页封装（静态内部类需显式声明泛型）
    private static class DataPage {
        int pageNumber;
        java.util.List<DataRow> rows;

        DataPage(int pageNumber, java.util.List<DataRow> rows) {
            this.pageNumber = pageNumber;
            this.rows = rows;
        }
    }

    // 数据行封装（JDK 1.6不支持LocalDate等新类型，用java.util.Date）
    private static class DataRow {
        int rowIndex;
        String companyName;
        String contractNo;
        String lessee;
        String businessType;
        java.util.Date leaseStartDate;
    }

    // 导出入口方法
    public void exportToExcel(String outputPath) throws Exception {
        SXSSFWorkbook workbook = null;
        FileOutputStream fos = null;

        try {
            // 2. 创建流式Excel工作簿（内存保留1000行）
            workbook = new SXSSFWorkbook(1000);
            Sheet sheet = workbook.createSheet("收入数据");
            createHeaderRow(sheet);

            // 3. 启动单线程写入Excel
            final Sheet finalSheet = sheet;
            Future<?> writerFuture = executor.submit(new Runnable() {
                @Override
                public void run() {
                    writeDataToSheet(finalSheet);
                }
            });

            // 4. 多线程分页读取数据
            int totalPages = calculateTotalPages();
            String sql = null;
            ResultSet rs = null;
            for (int page = 0; page < totalPages; page++) {
                try {
                    // 分页查询（LIMIT/OFFSET语法，MySQL兼容）
                    sql = "SELECT company_name, contract_no, lessee, business_type, lease_start_date " +
                                 "FROM income_data LIMIT ? OFFSET ?";
                    sql = "/*dialect*/SELECT\n" +
                    "\tCO.FNumber companyNum,   \n" +
                    "\tTC.FNumber ctNum,   \n" +
                    "\tC.FName_l2 customerName,   \n" +
                    "\tTBT.FName_l2 bizType,   \n" +
                    "\t(CASE \n" +
                    "\t\tWHEN IDE.CFIncomeType = 0 THEN '咨询费收入'\n" +
                    "\t\tWHEN IDE.CFIncomeType = 1 THEN '手续费收入'\n" +
                    "\t\tWHEN IDE.CFIncomeType = 2 THEN '利息收入'\n" +
                    "\t\tELSE ''\n" +
                    "\tEND) incomeType ,   \n" +
                    "\tCONVERT(VARCHAR(10), IDE.CFStartDate, 23) startDate,   \n" +
                    "\tCONVERT(VARCHAR(10), IDE.CFDepartureDate, 23) departureDate,   \n" +
                    "\tIDE.CFEndMonth endMonth,   \n" +
                    "\tIDE.CFStartMonth startMonth,   \n" +
                    "\tIDE.CFPeriod period,   \n" +
                    "\tIDE.CFDistributionSum amt\n" +
                    "FROM\n" +
                    "\tCT_BIL_IncomeDistributionEntry IDE\n" +
                    "INNER JOIN CT_BIL_IncomeDistribution IND ON IDE.FParentID = IND.FID\n" +
                    "INNER JOIN CT_BUS_TenantContract TC ON IND.CFBizNumberID = TC.FID\n" +
                    "INNER JOIN CT_BAS_TenBizType TBT ON TC.CFTenBizTypeID = TBT.FID\n" +
                    "INNER JOIN T_BD_Customer C ON IND.CFTenantID = C.FID\n" +
                    "INNER JOIN T_ORG_Company CO ON IND.CFCompanyID = CO.FID\n" +
                    "WHERE IDE.CFDistributionSum <> 0 AND IDE.CFDistributionSum IS NOT NULL order by companyNum, ctNum, period asc\n" +
                    "LIMIT " + PAGE_SIZE +" OFFSET " + page * PAGE_SIZE;
//                    rs = stmt.executeQuery();

                    rs = DBUtilsFacadeFactory.getRemoteInstance().executeQuery(sql);
                    // 转换数据行（单线程处理，确保页码顺序）
                    java.util.List<DataRow> rows = convertResultSetToRows(rs, page);
                    dataQueue.put(new DataPage(page, rows));
                } finally {
                    // JDK 1.6需手动关闭ResultSet和Statement
                    if (rs != null) try { rs.close(); } catch (SQLException e) { /* Ignored */ }
                }
            }

            // 5. 添加结束标记并等待写入完成
            dataQueue.put(END_MARKER);
            writerFuture.get();

            // 6. 写入文件
            fos = new FileOutputStream(outputPath);
            workbook.write(fos);

        } finally {
            // JDK 1.6资源关闭逻辑
            if (fos != null) try { fos.close(); } catch (Exception e) { /* Ignored */ }
            if (workbook != null) try { workbook.dispose(); } catch (Exception e) { /* Ignored */ }
            executor.shutdown();
        }
    }

    // --------------- 工具方法（兼容JDK 1.6）---------------
    private void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        String[] headers = {"公司简称", "业务合同号", "承租人", "业务类型", "起租日"};
        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }
    }

    private java.util.List<DataRow> convertResultSetToRows(ResultSet rs, int page) throws SQLException {
        java.util.List<DataRow> rows = new java.util.ArrayList<DataRow>();
        int startRowIndex = page * PAGE_SIZE + 1; // Excel行号从1开始（0是标题）
        while (rs.next()) {
            DataRow row = new DataRow();
            row.rowIndex = startRowIndex++;
            row.companyName = rs.getString("company_name");
            row.contractNo = rs.getString("contract_no");
            row.lessee = rs.getString("lessee");
            row.businessType = rs.getString("business_type");
            row.leaseStartDate = rs.getDate("lease_start_date");
            rows.add(row);
        }
        return rows;
    }

    private int calculateTotalPages() throws SQLException {
        Statement stmt = null;
        ResultSet rs = null;
        try {
            String sql = "/*dialect*/SELECT\n" +
            "\tcount(*)   \n" +
            "FROM\n" +
            "\tCT_BIL_IncomeDistributionEntry IDE\n" +
            "INNER JOIN CT_BIL_IncomeDistribution IND ON IDE.FParentID = IND.FID\n" +
            "INNER JOIN CT_BUS_TenantContract TC ON IND.CFBizNumberID = TC.FID\n" +
            "INNER JOIN CT_BAS_TenBizType TBT ON TC.CFTenBizTypeID = TBT.FID\n" +
            "INNER JOIN T_BD_Customer C ON IND.CFTenantID = C.FID\n" +
            "INNER JOIN T_ORG_Company CO ON IND.CFCompanyID = CO.FID\n" +
            "WHERE IDE.CFDistributionSum <> 0 AND IDE.CFDistributionSum IS NOT NULL\n";
            rs = DBUtilsFacadeFactory.getRemoteInstance().executeQuery(sql);
            rs.next();
            int totalRows = rs.getInt(1);
            return (totalRows + PAGE_SIZE - 1) / PAGE_SIZE;
        } catch (EASBizException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { /* Ignored */ }
            if (stmt != null) try { stmt.close(); } catch (SQLException e) { /* Ignored */ }
        }
		return 0;
    }

    // --------------- Excel写入线程 ---------------
    private void writeDataToSheet(Sheet sheet) {
        int currentPage = 0;
        while (true) {
            try {
                DataPage page = dataQueue.take();
                if (page == END_MARKER) break;

                // 确保按页码顺序写入（跳过乱序页）
                if (page.pageNumber != currentPage) {
                    dataQueue.put(page); // 重新入队
                    continue;
                }

                // 写入当前页数据
                for (DataRow row : page.rows) {
                    Row excelRow = sheet.createRow(row.rowIndex);
                    excelRow.createCell(0).setCellValue(row.companyName);
                    excelRow.createCell(1).setCellValue(row.contractNo);
                    excelRow.createCell(2).setCellValue(row.lessee);
                    excelRow.createCell(3).setCellValue(row.businessType);
                    
                    // 处理日期格式（JDK 1.6使用HSSFCellStyle）
                    if (row.leaseStartDate != null) {
                        Cell cell = excelRow.createCell(4);
                        CellStyle dateStyle = sheet.getWorkbook().createCellStyle();
                        dateStyle.setDataFormat((short) 14); // 格式代码14对应"m/d/yy"
                        cell.setCellValue(row.leaseStartDate);
                        cell.setCellStyle(dateStyle);
                    }
                }
                currentPage++;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // 主函数示例
    public static void main(String[] args) {
        LargeDataExporterByThread exporter = new LargeDataExporterByThread();
        try {
            exporter.exportToExcel("D:/income_data.xlsx");
            System.out.println("导出成功！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}