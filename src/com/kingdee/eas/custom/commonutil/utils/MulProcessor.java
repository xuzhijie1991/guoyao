package com.kingdee.eas.custom.commonutil.utils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.query.SQLExecutorFactory;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.person.PersonInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.util.app.DbUtil;
import com.kingdee.jdbc.rowset.IRowSet;
import com.kingdee.util.UuidException;

public class MulProcessor {
	private static final Logger logger = CoreUIObject
			.getLogger(MulProcessor.class);

	// 处理单批数据的方法
	private void processBatch(Context ctx, List<PersonInfo> batchData,
			int batchIndex) {
		System.out.println("Processing batch " + batchIndex + " with "
				+ batchData.size() + " items");
		// 实际处理逻辑，遍历 batchData 处理每条数据
		for (PersonInfo person : batchData) {
			// try {
			// fun();
			// } catch (EASBizException e) {
			// System.out.println("Processing batch Sign Error "
			// + person.getId().toString());
			// } catch (BOSException e) {
			// System.out.println("Processing batch Sign Error "
			// + person.getId().toString());
			// }
		}
	}

	// 分批处理方法
	public void processAllData(Context ctx, List<PersonInfo> allData,
			int batchSize, int threadPoolSize) throws InterruptedException {

		int totalSize = allData.size();
		int batchCount = (totalSize + batchSize - 1) / batchSize; //计算总批次数（向上取整）

		System.out.println("Total data: " + totalSize + ", Batch count: "
				+ batchCount);

		// 创建线程池
		BlockingQueue<Runnable> queue = new LinkedBlockingQueue<Runnable>();
		ExecutorService executor = new ThreadPoolExecutor(threadPoolSize,
				threadPoolSize, 0L, TimeUnit.MILLISECONDS, queue);

		// 创建同步计数器
		final CountDownLatch latch = new CountDownLatch(batchCount);
		final Context ctxTemp = ctx;
		// 分批提交任务
		for (int i = 0; i < batchCount; i++) {
			// 计算当前批次的起始和结束位置
			final int start = i * batchSize;
			int end = Math.min(start + batchSize, totalSize);
			// 获取当前批次的数据子集
			final List<PersonInfo> batch = new ArrayList<PersonInfo>(allData
					.subList(start, end));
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

	// 示例用法
	public static void runWithCtx(Context ctx) {
		// 1. 准备测试数据（实际项目中替换为真实数据）
		String sqlCount = "/*dialect*/SELECT count(1) total FROM T_BD_PERSON";
		int size = 0;
		try {
			IRowSet rowSetTotal = DbUtil.executeQuery(ctx, sqlCount);

			while (rowSetTotal.next()) {
				size = rowSetTotal.getInt(1);
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (size == 0) {
			logger.error(sqlCount + "语句未查询到数据");
			return;
		}

		List<PersonInfo> dataList = new ArrayList<PersonInfo>();
		String sql = "/*dialect*/SELECT FID,FNAME_L2  FROM T_BD_PERSON";

		try {
			IRowSet rowSet = DbUtil.executeQuery(ctx, sql);

			while (rowSet.next()) {
				PersonInfo personInfo = new PersonInfo();
				personInfo.setId(BOSUuid.read(rowSet.getString("FID")));
				personInfo.setName(rowSet.getString("FNAME_L2"));
				dataList.add(personInfo);
			}
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (UuidException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		// 2. 创建处理器
		MulProcessor processor = new MulProcessor();

		try {
			// 3. 分批处理（每批1万条，线程池大小8）
			processor.processAllData(ctx, dataList, 8000, 10);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Processing interrupted: " + e.getMessage());
		}
	}

	// 示例用法
	public static void runWithoutCtx(String companyNum) {
		// 1. 准备测试数据（实际项目中替换为真实数据）
		String sqlCount = "/*dialect*/select count(b.fid) total from CT_BIL_IncomeDistribution a " +
			" left join CT_BUS_TenantContract b " +
			" on a.CFBizNumberID = b.fid " +
			" left join T_ORG_COMPANY c " +
			" on c.fid = b.cFCompanyID " +
			" where b.CFEndDate > N'2025-07-01' " +
			" and b.cfislast = 1 and b.CFInterestState = 1 and c.fnumber = '" + companyNum + "'";
		int size = 0;
		try {
			IRowSet rowSetTotal = SQLExecutorFactory
					.getRemoteInstance(sqlCount).executeSQL();

			while (rowSetTotal.next()) {
				size = rowSetTotal.getInt(1);
			}
		} catch (BOSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (size == 0) {
			logger.error(sqlCount + "语句未查询到数据");
			return;
		}

		List<String> dataList = new ArrayList<String>();
		String sql = "/*dialect*/select b.fid from CT_BIL_IncomeDistribution a " +
		" left join CT_BUS_TenantContract b " +
		" on a.CFBizNumberID = b.fid " +
		" left join T_ORG_COMPANY c " +
		" on c.fid = b.cFCompanyID " +
		" where b.CFEndDate > N'2025-07-01' " +
		" and b.cfislast = 1 and b.CFInterestState = 1 and c.fnumber = '" + companyNum + "'";

		try {
			IRowSet rowSet = SQLExecutorFactory.getRemoteInstance(sql)
					.executeSQL();

			while (rowSet.next()) {
				dataList.add(rowSet.getString("FID"));
			}
		} catch (BOSException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (UuidException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		// 2. 创建处理器
		MulProcessor processor = new MulProcessor();

		try {
			// 3. 分批处理（每批1万条，线程池大小8）
			processor.processAllDataWithoutCtx(dataList, 1000, 10);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Processing interrupted: " + e.getMessage());
		}
	}

	// 分批处理方法
	public void processAllDataWithoutCtx(List<String> allData, int batchSize,
			int threadPoolSize) throws InterruptedException {

		int totalSize = allData.size();
		int batchCount = (totalSize + batchSize - 1) / batchSize; //计算总批次数（向上取整）

		System.out.println("Total data: " + totalSize + ", Batch count: "
				+ batchCount);

		// 创建线程池
		BlockingQueue<Runnable> queue = new LinkedBlockingQueue<Runnable>();
		ExecutorService executor = new ThreadPoolExecutor(threadPoolSize,
				threadPoolSize, 0L, TimeUnit.MILLISECONDS, queue);

		// 创建同步计数器
		final CountDownLatch latch = new CountDownLatch(batchCount);
		// 分批提交任务
		for (int i = 0; i < batchCount; i++) {
			// 计算当前批次的起始和结束位置
			final int start = i * batchSize;
			int end = Math.min(start + batchSize, totalSize);
			// 获取当前批次的数据子集
			final List<String> batch = new ArrayList<String>(allData.subList(
					start, end));
			final int batchIndex = i + 1;

			// 提交任务到线程池
			executor.submit(new Runnable() {
				@Override
				public void run() {
					try {
						processBatchWithoutCtx(batch, batchIndex);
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

	// 处理单批数据的方法
	private void processBatchWithoutCtx(List<String> batchData, int batchIndex) {
		System.out.println("Processing batch " + batchIndex + " with "
				+ batchData.size() + " items");
		// 实际处理逻辑，遍历 batchData 处理每条数据
		for (int i = 0; i < batchData.size(); i++) {
			try {
				CheckSRFBUtil.checkSRFB(batchData.get(i));
			} catch (BOSException e) {
				System.out.println("Processing batch Sign BOSException " + batchData.get(i));
			} catch (SQLException e) {
				System.out.println("Processing batch Sign SQLException " + batchData.get(i));
			} catch (EASBizException e) {
				System.out.println("Processing batch Sign EASBizException " + batchData.get(i));
			}
		}
	}
}
