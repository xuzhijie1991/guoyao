package com.kingdee.eas.tm.im.client;
import java.util.Date;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeCollection;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeFactory;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.custom.businessbills.TenantContractFactory;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.tm.im.MakeInvoiceEntryCollection;
import com.kingdee.eas.tm.im.MakeInvoiceEntryFactory;
import com.kingdee.eas.tm.im.MakeInvoiceEntryInfo;
import com.kingdee.eas.tm.im.MakeInvoiceInfo;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;
/**
 * 更新开票单任务·使用多线程
 * @author weishengli 
 * @date 2019.09.10
 */
public class UpdateMakeInvoiceTask implements ITask<ResultBean<String>, MakeInvoiceInfo> {
	//日志对象
	private static Logger logger = LoggerFactory.getLogger(UpdateMakeInvoiceTask.class);
	/**
	 * 更新开票单信息任务执行
	 */
	@Override
	public ResultBean<String> execute(MakeInvoiceInfo e, Map<String, Object> params) {
		String msg = updateMakeInvoice(e);
		//结果集
		ResultBean<String> resultBean = ResultBean.newInstance();
        resultBean.setData(msg);
		return resultBean;
	}
	/**
	 * 更新操作
	 * @param e
	 */
	private String updateMakeInvoice(MakeInvoiceInfo e) {
		//错误信息
		StringBuffer sb = new StringBuffer();
		try {
			//分录
			MakeInvoiceEntryCollection entries = e.getEntries();
			Object isPackage = entries.get(0).get("isPackage");
			Object isOutTable = entries.get(0).get("isOutTable");
			Object packageNameU = entries.get(0).get("packageName");
			Object projectNameU = entries.get(0).get("projectName");
			//DEP新增字段均为空，则更新，否则不更新
			if (isPackage == null || isOutTable == null || packageNameU == null || projectNameU == null) {
				//遍历分录赋值
				for (int j = 0; j < entries.size(); j++) {
					//分录对象
					MakeInvoiceEntryInfo entryInfo = entries.get(j);
					//开票名称
					String produceName = entryInfo.getProduceName();
					//开票内容不为空
					if(produceName != null && !"".equals(produceName)){
						if(produceName.indexOf("或有租金") > 0){//款项类型为租金本金
							String[] str = produceName.split("第");
							//设置新增的DEP字段内容-2020-04-22
							setDEPFeilds(entryInfo, str[0]);
						}else if(produceName.indexOf("利息") > 0){//款项类型为租金利息
							String[] str = produceName.split("第");
							//设置新增的DEP字段内容-2020-04-22
				        	setDEPFeilds(entryInfo, str[0]);
						}else if(produceName.indexOf("罚息") > 0){//款项类型为租金利息
							String[] str = produceName.split("第");
							//设置新增的DEP字段内容-2020-04-22
				        	setDEPFeilds(entryInfo, str[0]);
						}else if(produceName.indexOf("租金") > 0){//款项类型为或有租金
							String[] str = produceName.split("第");
							//设置新增的DEP字段内容-2020-04-22
				        	setDEPFeilds(entryInfo, str[0]);
						}else if(produceName.indexOf("本金") > 0){//款项类型为本金
							String[] str = produceName.split("第");
							//设置新增的DEP字段内容-2020-04-22
				        	setDEPFeilds(entryInfo, str[0]);
						}else{
							//汉字正则表达式
					        String reg = "[^\u4e00-\u9fa5]";
					        String costType = produceName.replaceAll(reg, "");
					        String[] split = produceName.split(costType);
					        if (split.length > 0) {
					        	//设置新增的DEP字段内容-2020-04-22
					        	setDEPFeilds(entryInfo, split[0]);
							}
						}
						//分录更新操作
						SelectorItemCollection sc = new SelectorItemCollection();
						sc.add(new SelectorItemInfo("isPackage"));
						sc.add(new SelectorItemInfo("isOutTable"));
						sc.add(new SelectorItemInfo("packageName"));
						sc.add(new SelectorItemInfo("projectName"));
						MakeInvoiceEntryFactory.getRemoteInstance().updatePartial(entryInfo, sc);
						sb.append("SUCCESSED>>>开票单[ ID："+e.getId().toString()+"]更新成功！\n");
						logger.info("SUCCESSED>>>开票单[ ID："+e.getId().toString()+"]更新成功！\n");
					}
				}
			}
		} catch (Exception e1) {
			sb.append("FAILED>>>开票单[ ID："+e.getId().toString()+"]更新失败！\n");
			logger.error("FAILED>>>开票单[ ID："+e.getId().toString()+"]更新失败！\n");
		} 
		return sb.toString();
	}
	/**
	 * 更新分录中DEP字段的内容值
	 * @param entryInfo
	 * @param split
	 * @throws BOSException
	 */
	private void setDEPFeilds(MakeInvoiceEntryInfo entryInfo, String contractNumber)throws BOSException {
		/*
		 * 开票单生成凭证相关操作关联字段同步
		 * @date 2020.04.21
		 * @author weishengli
		 */
		TenantContractCollection tenantContractCollection = TenantContractFactory.getRemoteInstance().getTenantContractCollection("select *,tenBizType.* where number = '"+contractNumber+"' and isLast = 1");
		if(tenantContractCollection.size()>0){
			//合同信息
			TenantContractInfo tenantContractInfo = tenantContractCollection.get(0);
			//资产包-对应自定义核算项中的编码
			String packageName = tenantContractInfo.getPackageName();
			//封包日
			Date packageDate = tenantContractInfo.getPackageDate();
			if(packageDate != null){
				entryInfo.setString("isPackage","1");
			}else{
				entryInfo.setString("isPackage","0");
			}
			//出表日
			Date exportDate = tenantContractInfo.getExportDate();
			if(exportDate != null){
				entryInfo.setString("isOutTable","1");
			}else{
				entryInfo.setString("isOutTable","0");
			}
			//资产包-自定义核算项
			GeneralAsstActTypeCollection generalAsstActTypePackageCollection = GeneralAsstActTypeFactory.getRemoteInstance().getGeneralAsstActTypeCollection("where number = '"+packageName+"'");
			if(generalAsstActTypePackageCollection.size()>0){
				entryInfo.put("packageName", generalAsstActTypePackageCollection.get(0));
			}
		}
		//项目-自定义核算项-此处移除到外面，目的：规避系统中合同不存在，但是自定义核算项中存在
		GeneralAsstActTypeCollection generalAsstActTypeProjectCollection = GeneralAsstActTypeFactory.getRemoteInstance().getGeneralAsstActTypeCollection("where number = '"+contractNumber+"'");
		if(generalAsstActTypeProjectCollection.size()>0){
			entryInfo.put("projectName", generalAsstActTypeProjectCollection.get(0));
		}
	}
}
