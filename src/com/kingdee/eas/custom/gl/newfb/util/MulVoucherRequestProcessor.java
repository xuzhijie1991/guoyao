package com.kingdee.eas.custom.gl.newfb.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.util.app.DbUtil;

public class MulVoucherRequestProcessor {
	private static final Logger logger = CoreUIObject
			.getLogger(MulVoucherRequestProcessor.class);

	private String serNo = "000000";
	private String[] columnArr = { "itemFlag", "asstActName2", "asstActNumber2",
			"asstActType2", "asstActName1", "asstActNumber1",
			"asstActType1", "assistAbstract", "asstSeq", "price", "qty",
			"creditAmount", "debitAmount", "originalAmount", "localRate",
			"measurement", "entryDC", "currencyNumber", "accountNumber",
			"entrySeq", "sourceBillId", "importKey", "cashier", "poster",
			"auditor", "creator", "voucherAbstract", "sourceSys",
			"voucherType", "bizDate", "bookedDate", "periodNumber",
			"periodYear", "voucherNumber", "companyNumber", "description", "dataLine" };
	private String insertSQL = null;
	private Map<String, Integer> colIndexs = null;
	private int batchSize = 0;
	private int threadSize = 0;
	public MulVoucherRequestProcessor(String serNo, List columnList, int batchSize, int threadSize) {
		this.serNo = serNo;
		this.batchSize = batchSize;
		this.threadSize = threadSize;
		StringBuilder sb = new StringBuilder(
				"insert into CT_CUS_VoucherLogDetails (FID, FNUMBER, FCreatorID, FCreateTime, FLastUpdateUserID, FLastUpdateTime, FControlUnitID, ");
		this.colIndexs = new HashMap<String, Integer>();
		for (int colIndex = 0; colIndex < columnList.size(); ++colIndex) {
			Object item = columnList.get(colIndex);
			if ((item == null) || (item.toString().trim().length() == 0)) {
				return;
			}
			String colName = item.toString().trim();
			this.colIndexs.put(colName, Integer.valueOf(colIndex));
		}
		StringBuilder sb1 = new StringBuilder("newbosid('47AA7407'), ").append("'").append(serNo)
			.append("', '00000000-0000-0000-0000-00000000000013B7DE7F', GETDATE(), '00000000-0000-0000-0000-00000000000013B7DE7F', GETDATE(), '00000000-0000-0000-0000-000000000000CCE7AED4', ");
		for (int i = 0; i < this.columnArr.length; i++) {
			String temp = this.columnArr[i];
			if ("description".equals(temp)) {
				sb.append("F").append(temp).append("_l2");
			} else if ("creator".equals(temp)) {
				sb.append("CF").append(temp).append("Str");
			} else {
				sb.append("CF").append(temp);;
			}
			if (i < this.columnArr.length - 1) {
				//非最后一个
				sb.append(", ");
				sb1.append("?, ");
			} else {
				sb1.append("?");
			}
		}
		sb.append(") VALUES (").append(sb1.toString()).append(")");
		System.out.println("CT_CUS_VoucherLogDetails构造插入语句：" + sb.toString());
		this.insertSQL = sb.toString();
	}

	// 处理单批数据的方法
	private void processBatch(Context ctx, List<List> batchData, int batchIndex) {
		System.out.println("Processing batch " + batchIndex + " with "
				+ batchData.size() + " items, serNo is : " + this.serNo);
		// 实际处理逻辑，遍历 batchData 处理每条数据
		List<Object> paramsList = new ArrayList<Object>();
		List list = null;
		for (int i = 0; i < batchData.size(); i++) {
			list = batchData.get(i);
			Object[] valObj = new Object[this.columnArr.length];
			for (int j = 0; j < this.columnArr.length; j++) {
				valObj[j] = getValue(list, this.columnArr[j]);
			}
			paramsList.add(valObj);
		}
		try {
			DbUtil.executeBatch(ctx, this.insertSQL, paramsList);
		} catch (BOSException e) {
			e.printStackTrace();
		}
	}

	// 分批处理方法
	public void processAllData(Context ctx, List<List> allData) throws InterruptedException {
		if (colIndexs == null) {
			System.out.println("colIndexs为空，不记录日志");
			return;
		}
		int totalSize = allData.size();
		int batchCount = (totalSize + this.batchSize - 1) / this.batchSize; //计算总批次数（向上取整）
		System.out.println("Total data: " + totalSize + ", Batch count: "
				+ batchCount);

		// 创建线程池
		BlockingQueue<Runnable> queue = new LinkedBlockingQueue<Runnable>();
		ExecutorService executor = new ThreadPoolExecutor(this.threadSize,
				this.threadSize, 0L, TimeUnit.MILLISECONDS, queue);

		// 创建同步计数器
		final CountDownLatch latch = new CountDownLatch(batchCount);
		final Context ctxTemp = ctx;
		// 分批提交任务
		for (int i = 0; i < batchCount; i++) {
			// 计算当前批次的起始和结束位置
			final int start = i * batchSize;
			int end = Math.min(start + batchSize, totalSize);
			// 获取当前批次的数据子集
			final List<List> batch = new ArrayList<List>(allData.subList(start,
					end));
			final int batchIndex = i + 1;

			// 提交任务到线程池
			executor.submit(new Runnable() {
				@Override
				public void run() {
					try {
						processBatch(ctxTemp, batch, batchIndex);
					} finally {
						latch.countDown(); // 任务完成计数器减一
					}
				}
			});
		}

		// 等待所有批次完成
		latch.await();

		// 关闭线程池
		executor.shutdown();
		System.out.println("All batches processed successfully");
	}

	protected String getValue(List<Object> row, String colName) {
		if (!(this.colIndexs.containsKey(colName))) {
			return null;
		}
		int colIndex = ((Integer) this.colIndexs.get(colName)).intValue();
		if ((colIndex >= 0) && (colIndex < row.size())) {
			Object value = row.get(colIndex);
			if (value != null) {
				return value.toString().trim();
			}
		}

		return null;
	}
	
	 // 方法1：计算 dataLine（行号从1开始）
    public int calculateDataLine(int batchIndex, int index) {
        // 公式：dataLine = 批次索引 × 每批大小 + 当前批次中的索引 + 1
        return (batchIndex - 1) * this.batchSize + index + 1;
    }
	// 示例用法
	// public static void run(Context ctx) {
	// // 1. 准备测试数据（实际项目中替换为真实数据）
	// String sqlCount = "/*dialect*/SELECT count(1) total FROM T_BD_PERSON";
	// int size = 0;
	// try {
	// IRowSet rowSetTotal = DbUtil.executeQuery(ctx, sqlCount);
	//
	// while (rowSetTotal.next()) {
	// size = rowSetTotal.getInt(1);
	// }
	// } catch (BOSException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// } catch (SQLException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	// if (size == 0) {
	// logger.error(sqlCount + "语句未查询到数据");
	// return;
	// }
	//
	// List<WSVoucherBean> dataList = new ArrayList<WSVoucherBean>();
	// String sql = "/*dialect*/SELECT FID,FNAME_L2  FROM T_BD_PERSON";
	//
	// try {
	// IRowSet rowSet = DbUtil.executeQuery(ctx, sql);
	//
	// while (rowSet.next()) {
	// PersonInfo personInfo = new PersonInfo();
	// personInfo.setId(BOSUuid.read(rowSet.getString("FID")));
	// personInfo.setName(rowSet.getString("FNAME_L2"));
	// dataList.add(personInfo);
	// }
	// } catch (BOSException e1) {
	// // TODO Auto-generated catch block
	// e1.printStackTrace();
	// } catch (UuidException e1) {
	// // TODO Auto-generated catch block
	// e1.printStackTrace();
	// } catch (SQLException e1) {
	// // TODO Auto-generated catch block
	// e1.printStackTrace();
	// }
	//
	// // 2. 创建处理器
	// MulVoucherRequestProcessor processor = new MulVoucherRequestProcessor();
	//
	// try {
	// // 3. 分批处理（每批1万条，线程池大小8）
	// processor.processAllData(ctx, dataList, 10000, 10);
	// } catch (InterruptedException e) {
	// Thread.currentThread().interrupt();
	// System.err.println("Processing interrupted: " + e.getMessage());
	// }
	// }
}
