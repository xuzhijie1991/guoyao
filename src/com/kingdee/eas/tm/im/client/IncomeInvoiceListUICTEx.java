package com.kingdee.eas.tm.im.client;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.businessbills.IncomeCertificationCollection;
import com.kingdee.eas.custom.businessbills.IncomeCertificationFactory;
import com.kingdee.eas.custom.businessbills.IncomeCertificationInfo;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.eas.tm.im.IncomeInvoiceCollection;
import com.kingdee.eas.tm.im.IncomeInvoiceFactory;
import com.kingdee.eas.tm.im.IncomeInvoiceInfo;
import com.kingdee.eas.tm.im.util.GenerateInvoiceMiddleBillUtil;
import com.kingdee.eas.tm.im.util.moreThread.ITask;
import com.kingdee.eas.tm.im.util.moreThread.MultiThreadUtils;
import com.kingdee.eas.tm.im.util.moreThread.ResultBean;

/**
 * 收票单ListUI扩展
 * @author weishengli
 * @date 2019.09.11
 * @description 标准产品·税务管理·收票单ListUI扩展
 */
public class IncomeInvoiceListUICTEx extends IncomeInvoiceListUI {

	/**
	 * 序列化串行标记
	 */
	private static final long serialVersionUID = -300158585010549752L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(IncomeInvoiceListUICTEx.class);

	/**
	 * UI構造
	 * @throws Exception
	 */
	public IncomeInvoiceListUICTEx() throws Exception {
		super();
	}

	/**
	 * 发票认证操作按钮Action
	 */
	/*@Override
	public void actionCertificate_actionPerformed(ActionEvent e) throws Exception {
		//super.actionCertificate_actionPerformed(e);
		
		 * 收票认证操作完成之后（兼容多选操作）：
		 * 	1、获取当前收票单相关信息；
		 * 2、使用收票单中有关于中间单据的信息；
		 * 3、生成中间单据进项认证单；
		 
		logger.info(">>> 生成进项认证单--START <<<");
		//检查选择的单据元素
		checkSelected();
		//已选则的单据ID集合
		ArrayList<?> selectedIdValues = getSelectedIdValues();
		//遍历List集合，进行后续操作
		for (int i = 0; i < selectedIdValues.size(); i++) {
			//查询条件
			EntityViewInfo evi  = new EntityViewInfo();
			//过滤器
			FilterInfo  filter = new FilterInfo();
			filter.getFilterItems().add(new FilterItemInfo("id",selectedIdValues.get(i),CompareType.EQUALS));//ID过滤
			evi.setFilter(filter);
			//查询器
			evi.getSelector().add(new SelectorItemInfo("*"));
			evi.getSelector().add(new SelectorItemInfo("company.*"));
			evi.getSelector().add(new SelectorItemInfo("contractNumber.*"));
			evi.getSelector().add(new SelectorItemInfo("costType.*"));
			IncomeInvoiceCollection incomeInvoiceCollection = IncomeInvoiceFactory.getRemoteInstance().getIncomeInvoiceCollection(evi);
			//获取需要生成的进项认证单对象·内存中
			IncomeCertificationInfo generateInvoiceMiddleBill = new GenerateInvoiceMiddleBillUtil().generateInvoiceMiddleBill(IncomeCertificationInfo.class, null, incomeInvoiceCollection.get(0));
			//判断是否已生成进项认证票单（对应进项认证摘要信息）
			IncomeInvoiceInfo incomeInvoiceInfo = incomeInvoiceCollection.get(0);
			//摘要判断条件
			StringBuffer conditions = new StringBuffer("");
			//是否需要生成进项认证单
			StringBuffer isNeedCreatIncomeCertification = new StringBuffer("");
			//合同
			TenantContractInfo tenantContractInfo = (TenantContractInfo)incomeInvoiceInfo.get("contractNumber");
			//合同编号
			String contractNumber = tenantContractInfo.getNumber();
			if (contractNumber != null && !"".equals(contractNumber)) {
				conditions.append(contractNumber);
			}else{
				isNeedCreatIncomeCertification.append("false");
			}
			//款项类型(仅传设备款和保险费支出)
			CostTypeInfo costType = (CostTypeInfo) incomeInvoiceInfo.get("costType");
			String costTypeStr = costType.getName();
			if ((costTypeStr != null && !"".equals(costTypeStr)) && ("设备款".equals(costTypeStr)|| "保险费支出".equals(costTypeStr))) {
				conditions.append(costType);
			}else{
				isNeedCreatIncomeCertification.append("false");
			}
			//期次
			if (incomeInvoiceInfo.get("periodNumber") != null && !"".equals(incomeInvoiceInfo.get("periodNumber").toString())) {
				conditions.append("第"+incomeInvoiceInfo.get("periodNumber")+"期");
			}
			//进项认证单集合
			IncomeCertificationCollection incomeCertificationCollection = IncomeCertificationFactory.getRemoteInstance().getIncomeCertificationCollection("where descripiton_H = '"+conditions.toString()+"'");
			if (incomeCertificationCollection.size() > 0) {
				isNeedCreatIncomeCertification.append("false");
			}else{
				isNeedCreatIncomeCertification.append("true");
			}
			//进项认证单
			if (generateInvoiceMiddleBill != null && !isNeedCreatIncomeCertification.toString().contains("false")) {
				//进项认证单保存
				IncomeCertificationFactory.getRemoteInstance().save(generateInvoiceMiddleBill);
			}else{
				logger.info("是否需要生成进项认证单："+isNeedCreatIncomeCertification);
			}
		}
		logger.info(">>> 生成进项认证单--END <<<");
	}*/
	
	
	/**
	 * 界面重载
	 */
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		//initUpdateMakeInvoice();此处不用去刷新，直接手动维护合同号、期次、款项类型
	}
	
	/**
	 * 初始化直接更新收票单数据·多线程
	 * @throws BOSException
	 */
	@SuppressWarnings("all")
	private void initUpdateMakeInvoice() throws BOSException {
		IncomeInvoiceCollection incomeInvoiceCollection = IncomeInvoiceFactory.getRemoteInstance().getIncomeInvoiceCollection();
		List<IncomeInvoiceInfo> dateList = new ArrayList<IncomeInvoiceInfo>();
		//将结果集转换为List
		for (int i = 0; i < incomeInvoiceCollection.size(); i++) {
			dateList.add(incomeInvoiceCollection.get(i));
		}
		//多任务处理
		if (dateList.size() > 0) {
			//创建多线程处理任务
			MultiThreadUtils<IncomeInvoiceInfo> threadUtils = MultiThreadUtils.newInstance(20);
			ITask<ResultBean<String>, IncomeInvoiceInfo> task = new UpdateIncomeInvoiceTask();
			// 执行多线程处理，并返回处理结果
			ResultBean<List<ResultBean<String>>> resultBean = threadUtils.execute(dateList, null, task);
		}
	}
}
