package com.kingdee.eas.tm.im.client;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.tm.im.IncomeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.IncomeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.IncomeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.IncomeInvoiceInfo;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
/**
 * 更新收票单任务·使用多线程
 * @author weishengli 
 * @date 2019.09.11
 */
public class UpdateIncomeInvoiceTask implements ITask<ResultBean<String>, IncomeInvoiceInfo> {
	//日志对象
	private static Logger logger = LoggerFactory.getLogger(UpdateIncomeInvoiceTask.class);
	
	/**
	 * 更新收票单信息任务执行
	 */
	@Override
	public ResultBean<String> execute(IncomeInvoiceInfo e, Map<String, Object> params) {
		String msg = updateIncomeInvoice(e);
		//结果集
		ResultBean<String> resultBean = ResultBean.newInstance();
        resultBean.setData(msg);
		return resultBean;
	}
	
	/**
	 * 更新操作
	 * @param e
	 */
	private String updateIncomeInvoice(IncomeInvoiceInfo e) {
		//错误信息
		StringBuffer sb = new StringBuffer();
		try {
			//分录
			IncomeInvoiceEntryCollection entries = e.getEntries();
			//存在分录的情况
			if (entries.size() > 0) {
				Object contractNumberObj = entries.get(0).get("contractNumber");
				Object costTypeObj = entries.get(0).get("costType");
				Object periodNumberObj = entries.get(0).get("periodNumber");
				//DEP新增字段均为空，则更新，否则不更新
				if (contractNumberObj == null && costTypeObj == null && periodNumberObj == null) {
					//遍历分录赋值
					for (int j = 0; j < entries.size(); j++) {
						//分录对象
						IncomeInvoiceEntryInfo entryInfo = entries.get(j);
						//收票名称
						String productName = entryInfo.getProductName();
						//收票内容不为空
						if(productName != null && !"".equals(productName)){
							if(productName.indexOf("租金") > 0){//款项类型为租金
								String[] str = productName.split("第");
								entryInfo.setString("contractNumber",str[0]);
								entryInfo.setString("costType","租金");
								entryInfo.setString("periodNumber",str[1].split("期")[0]);
							}else{
								//汉字正则表达式
								String reg = "[^\u4e00-\u9fa5]";
								String costType = productName.replaceAll(reg, "");
								entryInfo.setString("costType",costType);
								String[] split = productName.split(costType);
								if (split.length > 0) {
									entryInfo.setString("contractNumber",split[0]);
								}
							}
							//分录更新操作
							SelectorItemCollection sc = new SelectorItemCollection();
							sc.add(new SelectorItemInfo("contractNumber"));
							sc.add(new SelectorItemInfo("costType"));
							sc.add(new SelectorItemInfo("periodNumber"));
							IncomeInvoiceEntryFactory.getRemoteInstance().updatePartial(entryInfo, sc);
							sb.append("SUCCESSED>>>收票单[ ID："+e.getId().toString()+"]更新成功！\n");
							logger.info("SUCCESSED>>>收票单[ ID："+e.getId().toString()+"]更新成功！\n");
						}
					}
				}
			}
		} catch (Exception e1) {
			sb.append("FAILED>>>收票单[ ID："+e.getId().toString()+"]更新失败！\n");
			logger.error("FAILED>>>收票单[ ID："+e.getId().toString()+"]更新失败！\n");
		} 
		return sb.toString();
	}
}
