package com.kingdee.eas.custom.commonutil.utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import com.kingdee.eas.custom.commonutil.facade.DBUtilsFacadeFactory;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;

import java.io.FileOutputStream;
import java.sql.*;

public class LargeDataExporter {

    // 数据库配置（建议放到配置文件中）
    private static final String JDBC_URL = "jdbc:sqlserver://10.51.3.100:1433;databaseName=DB_001";
    private static final String USER = "sa";
    private static final String PASSWORD = "1qaz@WSX";

    public void exportIncomeDataToExcel(String outputPath) throws Exception {
        // 1. 创建流式Excel工作簿（保持1000行在内存，超过的写入临时文件）
        SXSSFWorkbook workbook = new SXSSFWorkbook(1000);
//        String className = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
//    	Class.forName(className);
//             Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);

            // 2. 创建Sheet和标题行
            Sheet sheet = workbook.createSheet("收入分布数据");
            String[] headers = {"公司简称", "业务合同编号", "承租人", "业务类型", "收入类型", "起租日", "资产出表日", "停息月", "起息月", "期间", "收入分布"};
            createHeaderRow(sheet, headers);

            // 3. 配置数据库查询（使用流式读取）
            String sql = "/*dialect*/SELECT\n" +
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
            "WHERE IDE.CFDistributionSum <> 0 AND IDE.CFDistributionSum IS NOT NULL order by companyNum, ctNum, period asc";
//            PreparedStatement stmt = conn.prepareStatement(sql, 
//                    ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
                
                // 设置fetchSize为分批获取数据（防止一次性加载到内存）
//                stmt.setFetchSize(1000); 
                IRowSet rs = DBUtilsFacadeFactory.getRemoteInstance().executeQuery(sql);
                rs.setFetchSize(1000);
//                ResultSet rs = stmt.executeQuery();
                    int rowNum = 1; // 数据行从第1行开始（标题是第0行）

                    // 4. 逐行读取数据并写入Excel
                    while (rs.next()) {
                        Row row = sheet.createRow(rowNum++);
                        populateRowData(rs, row);

                        // 定期flush数据到磁盘（可选，根据内存情况调整）
                        if (rowNum % 1000 == 0) {
                            ((SXSSFSheet) sheet).flushRows(1000); 
                        }
                }

            // 5. 写入Excel文件
            FileOutputStream fos = new FileOutputStream(outputPath); 
                workbook.write(fos);
            

            // 6. 清理临时文件（重要！）
            workbook.dispose();
    }

    // 创建标题行
    private void createHeaderRow(Sheet sheet, String[] headers) {
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }
    }

    // 填充数据行
    private void populateRowData(ResultSet rs, Row row) throws SQLException {
        int colIdx = 0;
        row.createCell(colIdx++).setCellValue(rs.getString("companyNum"));
        row.createCell(colIdx++).setCellValue(rs.getString("ctNum"));
        row.createCell(colIdx++).setCellValue(rs.getString("customerName"));
        row.createCell(colIdx++).setCellValue(rs.getString("bizType"));
        row.createCell(colIdx++).setCellValue(rs.getString("incomeType"));
        row.createCell(colIdx++).setCellValue(rs.getString("startDate"));
        row.createCell(colIdx++).setCellValue(rs.getString("departureDate"));
        row.createCell(colIdx++).setCellValue(rs.getString("endMonth"));
        row.createCell(colIdx++).setCellValue(rs.getString("startMonth"));
        row.createCell(colIdx++).setCellValue(rs.getString("period"));
        row.createCell(colIdx++).setCellValue(rs.getBigDecimal("amt").doubleValue());
    }

    public static void main(String[] args) {
        LargeDataExporter exporter = new LargeDataExporter();
        try {
            exporter.exportIncomeDataToExcel("D:/income_data.xlsx");
            System.out.println("导出成功！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}