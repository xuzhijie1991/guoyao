package com.kingdee.eas.cp.bc.client;

import java.awt.Component;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JLabel;

import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.swing.KDWorkButton;
import com.kingdee.bos.dao.IObjectCollection;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.framework.DynamicObjectFactory;
import com.kingdee.bos.metadata.bot.BOTMappingFactory;
import com.kingdee.bos.metadata.bot.BOTMappingInfo;
import com.kingdee.bos.metadata.bot.MappingTypeEnum;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.orm.ORMCoreException;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.base.botp.BotpHelper;
import com.kingdee.eas.base.dap.DAPTransformResult;
import com.kingdee.eas.base.dap.DAPTransformerFactory;
import com.kingdee.eas.base.dap.DAPVoucherTypeEnum;
import com.kingdee.eas.base.dap.IDAPTransformer;
import com.kingdee.eas.base.permission.client.longtime.ILongTimeTask;
import com.kingdee.eas.base.permission.client.longtime.LongTimeDialog;
import com.kingdee.eas.base.permission.client.util.UITools;
import com.kingdee.eas.basedata.scm.im.inv.InvException;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.cp.bc.BizAccountBillFactory;
import com.kingdee.eas.cp.bc.BizAccountBillInfo;
import com.kingdee.eas.cp.bc.BizCollBillBaseInfo;
import com.kingdee.eas.cp.bc.IBizAccountBill;
import com.kingdee.eas.custom.gl.dei.tool.DegitalElecInvoiceFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherFactory;
import com.kingdee.eas.fi.gl.VoucherInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.util.SysUtil;
import com.kingdee.eas.util.client.EASResource;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.UuidException;

/**
 * 费用报销单ListUI扩展
 * @author weishengli
 * @date 2020.03.10
 * @version v0.1
 * @description 标准产品【财务会计->费用管理->费用核算->费用报销单】ListUI扩展：<br/>
 * 			EAS系统在费用报销单序时簿界面时，选中对应报销单生成凭证时，生成的凭证的凭证号顺序与界面所选费用报销单排序顺序一致。
 */
public class BizExpenseAccountShareListUICTEx extends BizExpenseAccountShareListUI {
	/**
	 * 序列化串号
	 */
	private static final long serialVersionUID = 5259971677439047313L;
	private KDWorkButton btnPushXH = new KDWorkButton();
	private int successCount = 0, errorCount = 0, totalCount = 0;
	public BizExpenseAccountShareListUICTEx() throws Exception {
		super();
		extenFun();
	}
	
	@Override
	public void initUIToolBarLayout() {
		// TODO Auto-generated method stub
		super.initUIToolBarLayout();
		this.toolBar.add(btnPushXH);
	}
	@Override
	public void actionVoucher_actionPerformed(ActionEvent e) throws Exception {
		//检查所选元素
		checkSelected();
		/*
		 * @note 单据界面已控制生成凭证按钮与删除凭证按钮，此处不在校验
		 */
		/*for(int i = 0;i < billIdlist.size();i++){
			ObjectUuidPK objpk = new ObjectUuidPK(billIdlist.get(i).toString());
			BizCollBillBaseInfo billInfo = (BizCollBillBaseInfo)DynamicObjectFactory.getRemoteInstance().getValue(objpk.getObjectType(), objpk, getSelector());
			//是否已生成凭证
			if(billInfo.isIsVouchered()){
				MsgBox.showWarning(this,"已经生成凭证，不允许重复生成！");
				SysUtil.abort();
			}
		}*/
		String message = "正在生成凭证，请稍候...";
		LongTimeDialog dialog = UITools.getDialog(this);
		dialog.setLongTimeTask(new ILongTimeTask()
    	{
    		public Object exec() throws Exception {
    			//已选单据ID
    			ArrayList<?> billIdlist = getSelectedIdValues();
    			//错误信息承载
    			StringBuffer totalErrorMsg = new StringBuffer("");
    			for(int i = 0;i < billIdlist.size();i++){
    				//生成凭证
    				StringBuffer generateVoucher = generateVoucher(null, billIdlist.get(i));
    				//错误信息拼接
    				totalErrorMsg.append(generateVoucher);
    			}
    			return totalErrorMsg;
    		}
    		public void afterExec(Object arg0){
    			StringBuffer totalErrorMsg = (StringBuffer)arg0;
    			if(totalErrorMsg.length() <= 0){
    				MsgBox.showInfo("生成凭证成功！");
    			}else{
    				MsgBox.showWarning("生成凭证部分成功！");
    			}
    		}
    	});
		modifyLongTimeDialogAttribute(dialog, message);
		dialog.show();
		//刷新界面
		refreshList();
	}
	
	/**
	 * 获取选择器
	 * @return
	 */
	/*private static SelectorItemCollection getSelector() {
		SelectorItemCollection sic = new SelectorItemCollection();
		sic.add(new SelectorItemInfo("id"));
		sic.add(new SelectorItemInfo("isVouchered"));
		sic.add(new SelectorItemInfo("state"));
		return sic;
	}*/
	
	/**
	 * 界面弹窗控制
	 * @param longTimeDialog
	 * @param labelText
	 */
	public void modifyLongTimeDialogAttribute(LongTimeDialog longTimeDialog, String labelText) {Component[] componets = longTimeDialog.getContentPane().getComponents();
		for (int index = 0; index < componets.length; ++index) {
			Component component = componets[index];
			if (component instanceof JLabel) {
				((JLabel) component).setText(labelText);
				return;
			}
		}
	}
	
	/**
	 * 生成凭证
	 * @param ctx
	 * @param srcBillID 源单ID
	 * @param botpName  转换规则编码
	 * @throws InvException 
	 */
	public StringBuffer generateVoucher(Context ctx, Object srcBillID) throws InvException {
		StringBuffer errorMsg = new StringBuffer("");
		try {
			BOSUuid uuid = BOSUuid.read(srcBillID.toString());
			//费用报销单
			IBizAccountBill billBizInstance = BizAccountBillFactory.getRemoteInstance();
			BizAccountBillInfo bizAccountBillInfo = billBizInstance.getBizAccountBillCollection("select * where id = '" + uuid + "' ").get(0);
			/*
			 * 根据OA流程编码判断使用不同的模板
			 * @date 2020-03-19
			 * @author weishengli
			 */
			//默认使用合并模板
			String botpName = "bx-001-1-filter0copyHBcopy-1copycopycopy";
			//OA流程编码
			String oaFlowType = bizAccountBillInfo.getString("oaFlowType");
			boolean isAutoSubmit = true;
			if(oaFlowType.equals("01") ||  oaFlowType.equals("06") || oaFlowType.equals("07")){//01,03,05,06,07使用合并模板
				botpName = "bx-001-1-filter0copyHBcopy-1copycopycopy";
				isAutoSubmit = false;
			}else if(oaFlowType.equals("02") || oaFlowType.equals("04") ){//02,04使用差旅费模板
				botpName = "bx-001-1-chailvfeicopy";
			}else if(oaFlowType.equals("03") || oaFlowType.equals("05") ){
				botpName = "bx-001-1-filter0copyHBcopy-1copycopycopycopy_0320copy";
			}
			// 获取指定的转换规则
			BOTMappingInfo botMappingInfo  = BOTMappingFactory.getRemoteInstance().getBOTMappingInfo("where name = '" + botpName + "'");
			//判断规则是否存在
			if(botMappingInfo == null){
				throw new InvException(InvException.BOTPERROR,new String[] { botpName });
			}else{
				// 判断转换规则是否启用
				if (!botMappingInfo.getExtRule().isIsEffected()) {
					throw new InvException(InvException.BOTPERROR,new String[] { botpName });
				}
				SelectorItemCollection botSelectors = BotpHelper.getBOTPSelectors(botMappingInfo);
				// 调用凭证转换规则
				IDAPTransformer remoteInstance = DAPTransformerFactory.getRemoteInstance();
				DAPTransformResult transformResult = null;
				if (botMappingInfo.getMappingType().equals(MappingTypeEnum.SqlEngine)) {
					transformResult = remoteInstance.transformSQLE(
							new ObjectUuidPK[] { new ObjectUuidPK(uuid) },
							DAPVoucherTypeEnum.FIVoucher, botMappingInfo, botSelectors);
				} else {
					transformResult = billBizInstance.generateVoucher(
							new ObjectUuidPK[] { new ObjectUuidPK(uuid) },
							new ObjectUuidPK(botMappingInfo.getId()), botSelectors);
				}
				// 设置是否已经生成凭证
				bizAccountBillInfo.put("Fivouchered", true);
				SelectorItemCollection selectorItemCollection = new SelectorItemCollection();
				selectorItemCollection.add(new SelectorItemInfo("Fivouchered"));
				billBizInstance.updatePartial(bizAccountBillInfo, selectorItemCollection);
				//生成的凭证集合
				IObjectCollection voucherCollection = transformResult.getVoucherCollection();
				//自动提交凭证
				try {
					IObjectCollection vouCol = transformResult.getVoucherCollection();
					List<VoucherInfo> vouList = new ArrayList<VoucherInfo>();
					for (int i = 0; i < vouCol.size(); i++) {
//						vouList.add((VoucherInfo) vouCol.getObject(i));
						//除了对公的，其余凭证都自动提交
						if (isAutoSubmit) {
							VoucherInfo voucherInfo = (VoucherInfo)vouCol.getObject(i);
							//不会自动关闭
//							VoucherFactory.getRemoteInstance().submit(voucherInfo);
							//会自动关闭
							VoucherFactory.getRemoteInstance().submitVoucher(new ObjectUuidPK(voucherInfo.getId()));
						}
					}
//					VoucherFactory.getRemoteInstance().submitVoucherCollection(vouList);
					
				} catch (Exception e) {
					errorMsg.append(e.getMessage());
				}
			}
		} catch (Exception e) {
			errorMsg.append(e.getMessage());
		} 
		return errorMsg;
	}
	
	private void extenFun() {
		// TODO Auto-generated method stub
		btnPushXH.setVisible(true);
		btnPushXH.setEnabled(true);
		btnPushXH.setName("btnPushXH");
		btnPushXH.setText("推送星瀚预勾选");
		btnPushXH.setIcon(EASResource.getIcon("imgTbtn_checkprofit"));
		btnPushXH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pushXHFun(e);
			}
		});
	}
	
	private void pushXHFun(ActionEvent e) {
		// TODO Auto-generated method stub
		/*
		checkSelected();
		// 已选则的单据ID集合
		final ArrayList<?> selectedIdValues = getSelectedIdValues();
		LongTimeDialog dialog = new LongTimeDialog(new Frame());
		dialog.setTitle("推送星瀚预勾选");
		((JLabel) dialog.getContentPane().getComponent(1))
				.setText("推送星瀚预勾选......");
		dialog.setLongTimeTask(new ILongTimeTask() {
			public Object exec() throws Exception {
				
				JSONObject resultMsg = null;
				successCount = 0;
				errorCount = 0;
				totalCount = selectedIdValues.size();
				Set<String> billSet = new HashSet<String>();
				for (int i = 0; i < totalCount; i++) {
					String billId = selectedIdValues.get(i).toString();
					billSet.add(billId);
				}
				resultMsg = DegitalElecInvoiceFacadeFactory.getRemoteInstance().selectInvoice2XHFront(billSet);
				return resultMsg;
				
			}

			public void afterExec(Object obj) throws Exception {
				// 反馈信息
				JSONObject resultMsg = (JSONObject) obj;
				MsgBox.showDetailAndOK(null, resultMsg.getString("title"), resultMsg.getString("detail"), 1);
			}
		});
		dialog.show();
		*/
	}
}
