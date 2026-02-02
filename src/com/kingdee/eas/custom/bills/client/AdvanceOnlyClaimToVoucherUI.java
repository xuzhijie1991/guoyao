/**
 * 业务单据
 */
package com.kingdee.eas.custom.bills.client;

import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.Date;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.Context;
import com.kingdee.bos.ctrl.extendcontrols.KDBizPromptBox;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.bot.BOTRelationFactory;
import com.kingdee.bos.metadata.bot.BOTRelationInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemCollection;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.metadata.entity.SelectorItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.bos.util.BOSUuid;
import com.kingdee.eas.basedata.assistant.AccountBankInfo;
import com.kingdee.eas.basedata.assistant.BankInfo;
import com.kingdee.eas.basedata.master.account.AccountViewFactory;
import com.kingdee.eas.basedata.master.account.AccountViewInfo;
import com.kingdee.eas.basedata.master.account.client.AccountPromptBox;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeFactory;
import com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo;
import com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierFactory;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryCollection;
import com.kingdee.eas.custom.bills.AdvanceManagementEntryInfo;
import com.kingdee.eas.custom.bills.AdvanceManagementFactory;
import com.kingdee.eas.custom.bills.AdvanceManagementInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherEntryInfo;
import com.kingdee.eas.custom.businessbills.ActProVoucherFactory;
import com.kingdee.eas.custom.businessbills.ActProVoucherInfo;
import com.kingdee.eas.custom.businessbills.voucherState;
import com.kingdee.eas.fi.gl.GlUtils;
import com.kingdee.eas.fi.gl.IVoucherFacade;
import com.kingdee.eas.fi.gl.VoucherFacadeFactory;
import com.kingdee.eas.fi.gl.VoucherInfo.DynamicColumnInfo;
import com.kingdee.eas.util.app.ContextUtil;
import com.kingdee.eas.util.client.MsgBox;
import com.kingdee.util.UuidException;

/**
 * 仅认领至凭证操作UI
 * @author weishengli
 * @date 2019.12.10
 * @description 仅认领至凭证操作界面：根据所给规则生成对应的预制证
 */
public class AdvanceOnlyClaimToVoucherUI extends AbstractAdvanceOnlyClaimToVoucherUI
{
	/**
	 * 序列化标记
	 */
	private static final long serialVersionUID = 8782910501776667619L;
	//日志对象
	private static final Logger logger = CoreUIObject.getLogger(AdvanceOnlyClaimToVoucherUI.class);
	//辅助账类别承载
	AsstActTypeInfo asstActTypeInfo1 = new AsstActTypeInfo();
	AsstActTypeInfo asstActTypeInfo2 = new AsstActTypeInfo();
	//辅助账信息承载
	String assAct1ID = "",assAct1Name = "",assAct2ID = "",assAct2Name = "";;

	/**
	 * UI构造
	 */
	public AdvanceOnlyClaimToVoucherUI() throws Exception
	{
		super();
	}

	/**
	 * 窗口初始化
	 */
	@Override
	public void initUIContentLayout() {
		super.initUIContentLayout();
		setUITitle(" ");
	}
	
	/**
	 * 界面重载
	 */
	@Override
	public void onLoad() throws Exception {
		super.onLoad();
		//预收单ID信息
		String ID = getUIContext().get("advanceManagementId").toString();
		//生成预制证按钮可用
		this.creatPreVoucher.setEnabled(true);
		//预收数据
		AdvanceManagementInfo amInfo = AdvanceManagementFactory.getRemoteInstance().getAdvanceManagementInfo("select *,entrys.*,entrys.supplier.* where id ='"+ID+"'");
		//分录
		AdvanceManagementEntryCollection entrys = amInfo.getEntrys();
		//金额--注意：退款的预收此处处理会出错，前端限制 
		final BigDecimal totalAmount = entrys.get(0).getAmount();
		/*
		 * 1、当点击选中全部金额的时候，将金额框数值填写并置为灰色；
		 * 2、设置F7对应的Query
		 * 3、设置辅助账内容（根据科目对应辅助账类别）
		 * 4、创建新的预制证对象
		 */
		//添加全部认领单选框值改变事件
		this.isAllReceipt.addChangeListener(new ChangeListener(){
			@Override
			public void stateChanged(ChangeEvent e) {
				boolean isShowAccount = isAllReceipt.getSelected()== 16 ? false: true;
				if(isShowAccount){
					//设置值
					txtReceiptAmount.setText(totalAmount.toString());
					//设置不可用
					txtReceiptAmount.setEnabled(false);
				}else{
					//设置值
					txtReceiptAmount.setText("");
					//设置可用
					txtReceiptAmount.setEnabled(true);
				}
			}
		});
		
		//会计科目树状显示
		makeAccountF7(this.kDCredit,this,false);
		//添加科目F7值改变事件
		this.kDCredit.addChangeListener(new ChangeListener(){
			@Override
			public void stateChanged(ChangeEvent e) {
				if(kDCredit.getValue() != null){
					try {
						setAcctType((AccountViewInfo)kDCredit.getValue());
					} catch (Exception e1) {
						logger.error("赋值出错，请检查。"+e1.getLocalizedMessage());
					}
				}
			}
		});
		
	}
	
	/**
	 * 字段存储
	 */
	public void storeFields()
	{
		super.storeFields();
	}

	/**
	 * 生成预制证按钮功能
	 */
	public void actionCreatPreVoucher_actionPerformed(ActionEvent e) {
		try {
			//父页面
			Object object = this.getUIContext().get("Owner");
			//预收单ID信息
			String ID = getUIContext().get("advanceManagementId").toString();
			//预收信息
			AdvanceManagementInfo amInfo = AdvanceManagementFactory.getRemoteInstance().getAdvanceManagementInfo("select *,entrys.*,entrys.supplier.* where id ='"+ID+"'");
			/*
			 * 1、检验必填项；
			 * 2、创建预制证对象；
			 * 3、反写预收管理信息（创建一个金额为负数的记录）；
			 */
			boolean checkRequire = checkRequire();
			if(checkRequire){
				boolean isCreatedVoucher = creatPreVoucher(amInfo);
				//预制证生成成功的时候-生成预收单
				if(isCreatedVoucher){
					boolean isSuccess = creatAdvanceManager(amInfo);
					if(isSuccess){
						//4、关闭该弹窗
						this.disposeUIWindow();
						//5、刷新父页面（收尾）
						AdvanceManagementListUI advanceManagementListUI = (AdvanceManagementListUI) object;
						advanceManagementListUI.refreshList();
						//弹框
						MsgBox.showInfo("认领至凭证成功！");
					}else{
						MsgBox.showError("预制证生成成功，但对应的预收核销单生成失败，请查看！");
					}
				}else{
					MsgBox.showError("预制证生成失败，请查看！");
				}
			}
		} catch (ClassCastException e1) {
			MsgBox.showWarning("核算项请点击确认进行选择！");
		}catch (ParseException e1) {
			MsgBox.showWarning(e1.getLocalizedMessage().toString());
		}catch (Exception e2) {
			MsgBox.showDetailAndOK(null, "认领至凭证失败，请查看详细信息！",e2.getLocalizedMessage().toString(), 5);
		}
	}
	
	/**
	 * 生成平的预收记录
	 * @param amInfo
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private boolean creatAdvanceManager(AdvanceManagementInfo amInfo) throws EASBizException, BOSException {
		//克隆信息
		AdvanceManagementInfo cloneInfo = (AdvanceManagementInfo)amInfo.clone();
		//设置新的ID
		cloneInfo.setId(BOSUuid.create("CF1B999E"));
		//新的分录信息
		AdvanceManagementEntryCollection entrysNew = new AdvanceManagementEntryCollection();
		//旧的分录信息
		AdvanceManagementEntryCollection entrysOld = amInfo.getEntrys();
		for (int i = 0; i < entrysOld.size(); i++) {
			//旧的分录信息
			AdvanceManagementEntryInfo advanceManagementEntryInfo = entrysOld.get(i);
			//新的ID
			advanceManagementEntryInfo.setId(BOSUuid.create("90D9D174"));
			//设置金额
			advanceManagementEntryInfo.setAdvanceAmount(new BigDecimal(this.txtReceiptAmount.getText()));
			advanceManagementEntryInfo.setAmount(new BigDecimal(this.txtReceiptAmount.getText()).multiply(new BigDecimal("-1")));
			entrysNew.add(advanceManagementEntryInfo);
		}
		//设置分录·先清空-后赋值
		cloneInfo.getEntrys().clear();
		cloneInfo.getEntrys().addCollection(entrysNew);
		//put标记，用于其他信息反写
		cloneInfo.put("isBackContract", true);
		//保存
		IObjectPK ID = AdvanceManagementFactory.getRemoteInstance().save(cloneInfo);
		if(ID != null){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 创建预制证对象
	 * @param amInfo 预收信息
	 * @return
	 * @throws BOSException 
	 * @throws EASBizException 
	 * @throws SQLException 
	 * @throws UuidException 
	 * @throws ParseException 
	 */
	private boolean creatPreVoucher(AdvanceManagementInfo amInfo) throws EASBizException, BOSException, UuidException, SQLException, ParseException {
		//成功标记
		boolean flag = true;
		//预制证承载对象
		ActProVoucherInfo actProVoucherInfo = new ActProVoucherInfo();
		//空值处理
		if(amInfo == null){
			logger.warn("预收单未找到！");
			flag = false;
		}else{
			//表头信息·公司、凭证日期（当前时间）、业务日期（当前时间）、事项、凭证状态、编码·虚体下不让操作·日期为银行收款日期2020.01.02
			actProVoucherInfo.setCompany(SysContext.getSysContext().getCurrentFIUnit());
			actProVoucherInfo.setBizDate(new Date());
			actProVoucherInfo.setEvent("预收认领（仅认领至凭证）");
			actProVoucherInfo.setVoucherState(voucherState.pro);
			actProVoucherInfo.setNumber(String.valueOf(new Date().getTime()));
			actProVoucherInfo.setCU(SysContext.getSysContext().getCurrentCtrlUnit());
			actProVoucherInfo.setSourceBillId(amInfo.getId().toString());
			/*
			 * 借方分录（预收账款-其他）
			 */
			ActProVoucherEntryInfo debitEntry = new ActProVoucherEntryInfo();
			//科目
			debitEntry.setAccountNumber("2203009");
			AccountViewInfo accountViewInfo = AccountViewFactory.getRemoteInstance().getAccountViewInfo("where number = '2203009' and companyID = '"+SysContext.getSysContext().getCurrentFIUnit().getId().toString()+"'");
			debitEntry.setAccount(accountViewInfo);
			//金额
			debitEntry.setDebit(new BigDecimal(this.txtReceiptAmount.getText()));
			//辅助账1·默认供应商-2020.01.03具体供应商
			AsstActTypeInfo asstActTypeInfo = new AsstActTypeInfo();
			asstActTypeInfo.setId(BOSUuid.read("YW3xsAEJEADgAAVEwKgTB0c4VZA="));
			//辅助账类别
			debitEntry.setAsstAccount1(asstActTypeInfo);
			//具体供应商，没有对应供应商的时候为默认供应商
			if(amInfo.getEntrys().size() > 0){
				AdvanceManagementEntryInfo advanceManagementEntryInfo = amInfo.getEntrys().get(0);
				//凭证日期·银行日期
				actProVoucherInfo.setVoucherDate(advanceManagementEntryInfo.getBankDate());
				//辅助账内容
				debitEntry.setAsstActTypeID1(advanceManagementEntryInfo.getSupplier().getId().toString());
				debitEntry.setAsstActTypeName1(advanceManagementEntryInfo.getSupplier().getName());
			}else{
				//凭证日期·业务日期
				actProVoucherInfo.setVoucherDate(new Date());
				//辅助账内容
				debitEntry.setAsstActTypeID1("IBUAAAAAYb43xn38");
				debitEntry.setAsstActTypeName1("默认值");
			}
			//摘要
			debitEntry.setRemark(this.kDTextArea1.getText());
			/*
			 * 贷方分录 
			 */
			ActProVoucherEntryInfo creditEntry = new ActProVoucherEntryInfo();
			//科目
			AccountViewInfo accountViewCreditInfoCredit = (AccountViewInfo)kDCredit.getValue();
			creditEntry.setAccountNumber(accountViewCreditInfoCredit.getNumber());
			creditEntry.setAccount(accountViewCreditInfoCredit);
			//科目对应辅助账类型ID和名称赋值
			setAssActInfomation(accountViewCreditInfoCredit);
			//金额
			creditEntry.setCredit(new BigDecimal(this.txtReceiptAmount.getText()));
			//辅助账
			if(asstActTypeInfo1 != null){
				creditEntry.setAsstAccount1(asstActTypeInfo1);
				creditEntry.setAsstActTypeID1(assAct1ID);
				creditEntry.setAsstActTypeName1(assAct1Name);
			}else{
				creditEntry.setAsstAccount1(null);
				creditEntry.setAsstActTypeID1("");
				creditEntry.setAsstActTypeName1("");
			}
			if(asstActTypeInfo2 != null){
				creditEntry.setAsstAccount2(asstActTypeInfo2);
				creditEntry.setAsstActTypeID2(assAct2ID);
				creditEntry.setAsstActTypeName2(assAct2Name);
			}else{
				creditEntry.setAsstAccount2(null);
				creditEntry.setAsstActTypeID2("");
				creditEntry.setAsstActTypeName2("");
			}
			//摘要
			creditEntry.setRemark(this.kDTextArea1.getText());
			//添加到预制证单据中
			actProVoucherInfo.getEntrys().add(creditEntry);
			actProVoucherInfo.getEntrys().add(debitEntry);
			//保存预制证
			IObjectPK id = ActProVoucherFactory.getRemoteInstance().save(actProVoucherInfo);
			if(id ==null){
				logger.warn("保存预制证失败！");
				flag = false;
			}else{
				creatBotpRelation(null,amInfo.getId().toString(),id);
			}
		}
		return flag;
	}
	
	/**
	 * 设置辅助账对应的信息
	 * @param accountView  科目
	 * @throws BOSException 
	 * @throws EASBizException 
	 */
	private void setAssActInfomation(AccountViewInfo accountViewInfo) throws EASBizException, BOSException,  ParseException {
		//辅助核算内容
		IVoucherFacade voucherFacade = VoucherFacadeFactory.getRemoteInstance();
		Object[] fetchAssColumnInfo = null;
		if(accountViewInfo.getCAA() != null){
			fetchAssColumnInfo = voucherFacade.fetchAssColumnInfo(accountViewInfo.getId().toString(), accountViewInfo.getCAA().getId().toString(), null);
			if ((fetchAssColumnInfo != null) && (fetchAssColumnInfo.length > 0)) {
				//辅助核算项类型1、2
				DynamicColumnInfo[] dyColumnInfos = (DynamicColumnInfo[])(DynamicColumnInfo[])fetchAssColumnInfo[0];
				for (int j = 0; j < dyColumnInfos.length; ++j){
					DynamicColumnInfo dyColumnInfo = dyColumnInfos[j];
					AsstActTypeInfo actTypeInfo =AsstActTypeFactory.getRemoteInstance().getAsstActTypeInfo(new ObjectUuidPK(dyColumnInfo.getId()));
					//辅助账类别
					String actTypeName = actTypeInfo.getName();
					if ("银行账户".equals(actTypeName)) {
						if(j == 0){
							if(this.kDAuxiliary1.getValue() ==null || "".equals(this.kDAuxiliary1.getValue())){
								throw new ParseException("辅助账：银行账户-不能为空！",0);
							}else{
								//设置属性
								AccountBankInfo accountBankInfo = (AccountBankInfo)this.kDAuxiliary1.getValue();
								assAct1ID =  accountBankInfo.getId().toString();
								assAct1Name =  accountBankInfo.getName();
							}
						}else if(j == 1){
							if(this.kDAuxiliary2.getValue() ==null || "".equals(this.kDAuxiliary2.getValue())){
								throw new ParseException("辅助账：银行账户-不能为空！",0);
							}else{
								//设置属性
								AccountBankInfo accountBankInfo = (AccountBankInfo)this.kDAuxiliary2.getValue();
								assAct2ID =  accountBankInfo.getId().toString();
								assAct2Name =  accountBankInfo.getName();
							}
						}
					}else if("直接融资".equals(actTypeName)){
						if(j == 0){
							if(this.kDAuxiliary1.getValue() ==null || "".equals(this.kDAuxiliary1.getValue())){
								throw new ParseException("辅助账：金融机构-不能为空！",0);
							}else{
								//设置属性
								GeneralAsstActTypeInfo generalAsstActTypeInfo = (GeneralAsstActTypeInfo)this.kDAuxiliary1.getValue();
								assAct1ID =  generalAsstActTypeInfo.getId().toString();
								assAct1Name =  generalAsstActTypeInfo.getName();
							}
						}else if(j == 1){
							if(this.kDAuxiliary2.getValue() ==null || "".equals(this.kDAuxiliary2.getValue())){
								throw new ParseException("辅助账：金融机构-不能为空！",0);
							}else{
								//设置属性
								GeneralAsstActTypeInfo generalAsstActTypeInfo = (GeneralAsstActTypeInfo)this.kDAuxiliary2.getValue();
								assAct2ID =  generalAsstActTypeInfo.getId().toString();
								assAct2Name =  generalAsstActTypeInfo.getName();
							}
						}
					}else if("金融机构".equals(actTypeName)){
						if(j == 0){
							if(this.kDAuxiliary1.getValue() ==null || "".equals(this.kDAuxiliary1.getValue())){
								throw new ParseException("辅助账：金融机构-不能为空！",0);
							}else{
								//设置属性
								BankInfo accountBankInfo = (BankInfo)this.kDAuxiliary1.getValue();
								assAct1ID =  accountBankInfo.getId().toString();
								assAct1Name =  accountBankInfo.getName();
							}
						}else if(j == 1){
							if(this.kDAuxiliary2.getValue() ==null || "".equals(this.kDAuxiliary2.getValue())){
								throw new ParseException("辅助账：金融机构-不能为空！",0);
							}else{
								//设置属性
								BankInfo accountBankInfo = (BankInfo)this.kDAuxiliary2.getValue();
								assAct2ID =  accountBankInfo.getId().toString();
								assAct2Name =  accountBankInfo.getName();
							}
						}
					}else if("项目".equals(actTypeName)){
						if(j == 0){
							if(this.kDAuxiliary1.getValue() ==null || "".equals(this.kDAuxiliary1.getValue())){
								throw new ParseException("辅助账：项目-不能为空！",0);
							}else{
								//设置属性
								GeneralAsstActTypeInfo generalAsstActTypeInfo = (GeneralAsstActTypeInfo)this.kDAuxiliary1.getValue();
								assAct1ID =  generalAsstActTypeInfo.getId().toString();
								assAct1Name =  generalAsstActTypeInfo.getName();
							}
						}else if(j == 1){
							if(this.kDAuxiliary2.getValue() ==null || "".equals(this.kDAuxiliary2.getValue())){
								throw new ParseException("辅助账：项目-不能为空！",0);
							}else{
								//设置属性
								GeneralAsstActTypeInfo generalAsstActTypeInfo = (GeneralAsstActTypeInfo)this.kDAuxiliary2.getValue();
								assAct2ID =  generalAsstActTypeInfo.getId().toString();
								assAct2Name =  generalAsstActTypeInfo.getName();
							}
						}
					}else if("供应商".equals(actTypeName)){
						if(j == 0){
							if(this.kDAuxiliary1.getValue() ==null || "".equals(this.kDAuxiliary1.getValue())){
								throw new ParseException("辅助账：供应商-不能为空！",0);
							}else{
								//设置属性
								SupplierInfo accountBankInfo = (SupplierInfo)this.kDAuxiliary1.getValue();
								assAct1ID =  accountBankInfo.getId().toString();
								assAct1Name =  accountBankInfo.getName();
							}
						}else if(j == 1){
							if(this.kDAuxiliary2.getValue() ==null || "".equals(this.kDAuxiliary2.getValue())){
								throw new ParseException("辅助账：供应商-不能为空！",0);
							}else{
								//设置属性
								SupplierInfo accountBankInfo = (SupplierInfo)this.kDAuxiliary2.getValue();
								assAct2ID =  accountBankInfo.getId().toString();
								assAct2Name =  accountBankInfo.getName();
							}
						}
					}
				}
			}
		}		
	}

	/**
	 * 校验当前界面中的必填项
	 * @author weishengli
	 * @date 2019.12.15
	 * @description 校验仅认领至凭证界面的必填项
	 */
	private boolean checkRequire() {
		//结果承载
		boolean isCheckTrue = true;
		//必填项1：金额
		if(this.txtReceiptAmount.getText() != null && "".equals(this.txtReceiptAmount.getText())){
			MsgBox.showWarning("认领金额必填！");
			isCheckTrue = false;
		}else{
			//必填项2：贷方科目
			if(this.kDCredit.getValue() == null){
				MsgBox.showWarning("贷方科目必填！");
				isCheckTrue = false;
			}
		}
		return isCheckTrue;
	}

	/*会计科目F7过滤*/
	public static void makeAccountF7(KDBizPromptBox bizPrompt,CoreUIObject coreui, boolean isProfitCenter) {
	            CompanyOrgUnitInfo company = SysContext.getSysContext().getCurrentFIUnit();
	            try {
	                  company = GlUtils.getCompanyById(company.getId().toString());
	            } catch (EASBizException e) {
	                  logger.error(e.getMessage());
	            } catch (BOSException e) {
	                  logger.error(e.getMessage());
	            }
	            FilterInfo filter = new FilterInfo();
	            FilterItemCollection fic = filter.getFilterItems();
	            fic.add(new FilterItemInfo("companyID.id", company.getId().toString()));
	            if (company.getAccountTable() != null) {
	                  fic.add(new FilterItemInfo("accountTableID.id", company.getAccountTable().getId().toString()));
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 and #2");
	                  }else{
	                        filter.setMaskString("#0 and #1");
	                  }
	            } else {
	                  if (isProfitCenter) {
	                        fic.add(new FilterItemInfo("IsProfitCenter", Boolean.TRUE));
	                        filter.setMaskString("#0 and #1 ");
	                  }else{
	                        filter.setMaskString("#0");
	                  }
	            }
	            AccountPromptBox apb = new AccountPromptBox(coreui, company, filter,false, true);
	            EntityViewInfo myevi = new EntityViewInfo();
	            myevi.setFilter(filter);
	            bizPrompt.setSelector(apb);
	            bizPrompt.setEntityViewInfo(myevi);
	            bizPrompt.setEditable(true);
	            bizPrompt.setEditFormat("$number$");
	            bizPrompt.setDisplayFormat("$longName$");
	            bizPrompt.setCommitFormat("$number$");
	            bizPrompt.setQueryInfo("com.kingdee.eas.basedata.master.account.app.F7AccountViewQuery");
	            SelectorItemCollection sc = new SelectorItemCollection();
	            sc.add(new SelectorItemInfo("*"));
	            sc.add(new SelectorItemInfo("CAA.*"));
	            bizPrompt.setSelectorCollection(sc);
	      }
	
	/**
	 * 设置动态辅助账内容
	 * @param accountViewInfo
	 * @throws EASBizException
	 * @throws BOSException
	 */
	public void setAcctType(AccountViewInfo accountViewInfo) throws EASBizException, BOSException{
		//辅助核算内容
		IVoucherFacade voucherFacade = VoucherFacadeFactory.getRemoteInstance();
		Object[] fetchAssColumnInfo = null;
		if(accountViewInfo.getCAA() != null){
			fetchAssColumnInfo = voucherFacade.fetchAssColumnInfo(accountViewInfo.getId().toString(), accountViewInfo.getCAA().getId().toString(), null);
			if ((fetchAssColumnInfo != null) && (fetchAssColumnInfo.length > 0)) {
				//辅助核算项类型1、2
				DynamicColumnInfo[] dyColumnInfos = (DynamicColumnInfo[])(DynamicColumnInfo[])fetchAssColumnInfo[0];
				for (int j = 0; j < dyColumnInfos.length; ++j){
					DynamicColumnInfo dyColumnInfo = dyColumnInfos[j];
					AsstActTypeInfo actTypeInfo =AsstActTypeFactory.getRemoteInstance().getAsstActTypeInfo(new ObjectUuidPK(dyColumnInfo.getId()));
					//辅助账类别
					String actTypeName = actTypeInfo.getName();
					//过滤器
					EntityViewInfo evInfo = new EntityViewInfo();
					//F7Query信息
					String queryInfo = "";
					//辅助账lable
					String fzzLable = "";
					if ("银行账户".equals(actTypeName)) {
						fzzLable="银行账户";
						queryInfo = "com.kingdee.eas.basedata.assistant.app.F7AccountBankQuery";
					}else if("直接融资".equals(actTypeName)){
						fzzLable="直接融资";
						FilterInfo filter = new FilterInfo();
						filter.getFilterItems().add(new FilterItemInfo("group.id","IBUAAAAAE5YF0s0M",CompareType.EQUALS));
						evInfo.setFilter(filter);
						//自定义核算项
						queryInfo="com.kingdee.eas.basedata.master.auxacct.app.F7GeneralAsstActTypeQuery";
					}else if("金融机构".equals(actTypeName)){
						fzzLable="金融机构";
						queryInfo="com.kingdee.eas.basedata.assistant.app.F7BankQuery";
					}else if("项目".equals(actTypeName)){
						fzzLable="项目";
						FilterInfo filter = new FilterInfo();
						filter.getFilterItems().add(new FilterItemInfo("group.id","IBUAAAAAE5AF0s0M",CompareType.EQUALS));
						evInfo.setFilter(filter);
						//自定义核算项
						queryInfo="com.kingdee.eas.basedata.master.auxacct.app.F7GeneralAsstActTypeQuery";
					}else if("供应商".equals(actTypeName)){
						fzzLable="供应商";
						queryInfo="com.kingdee.eas.basedata.master.cssp.app.F7SupplierQuery";
					}
					if((j+1) == 1){
						//设置属性
						this.kDAuxiliary1.setEntityViewInfo(evInfo);
						this.kDLabelAuxiliary1.setText(fzzLable+"：");
						//核算项Query
						this.kDAuxiliary1.setQueryInfo(queryInfo);
						//核算项类别
						asstActTypeInfo1 = actTypeInfo;
						//设置默认初始值
						if("供应商".equals(actTypeName)){
							SupplierInfo supplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo("where id = 'IBUAAAAAYb43xn38'");
							if(supplierInfo != null){
								kDAuxiliary2.setValue(supplierInfo);
							}
						}
					}else{
							//设置属性
							this.kDAuxiliary2.setEntityViewInfo(evInfo);
							this.kDLabelAuxiliary2.setText(fzzLable+"：");
							//核算项Query
							this.kDAuxiliary2.setQueryInfo(queryInfo);
							//核算项
							this.kDAuxiliary2.setEditable(true);
							this.kDAuxiliary2.setEnabled(true);
							//核算项类别
							asstActTypeInfo2 = actTypeInfo;
							//设置默认初始值
							if("供应商".equals(actTypeName)){
								SupplierInfo supplierInfo = SupplierFactory.getRemoteInstance().getSupplierInfo("where id = 'IBUAAAAAYb43xn38'");
								if(supplierInfo != null){
									kDAuxiliary2.setValue(supplierInfo);
								}
							}
					}
					//控制只有一个核算项
					if(dyColumnInfos.length == 1){
						//设置属性
						this.kDLabelAuxiliary2.setText("核算项2：");
						//核算项
						this.kDAuxiliary2.setEditable(false);
						this.kDAuxiliary2.setEnabled(false);
						//核算项类别
						asstActTypeInfo1 = null;
					}
					//设置提交
					kDAuxiliary1.setEditFormat("$name$");
					kDAuxiliary1.setDisplayFormat("$name$");
					kDAuxiliary1.setCommitFormat("$name$");
					kDAuxiliary2.setEditFormat("$name$");
					kDAuxiliary2.setDisplayFormat("$name$");
					kDAuxiliary2.setCommitFormat("$name$");
				}
			}
		}		
	}
	/**
	 * 创建BOTP关系
	 * @param ctx 
	 * @param sourceBillId
	 * @param voucherid
	 * @throws BOSException
	 * @throws SQLException 
	 * @throws UuidException 
	 */
	private void creatBotpRelation(Context ctx, String sourceBillId, IObjectPK voucherid) throws BOSException, UuidException, SQLException {
			//ID重构
			if (sourceBillId.contains("_")) {
				sourceBillId = sourceBillId.split("_")[0];
			}
			BOTRelationInfo botRelationInfo = new BOTRelationInfo();
			String currentUserID  = "";
			if (ctx != null) {
				currentUserID = ContextUtil.getCurrentUserInfo(ctx).getId().toString();
			}else{
				currentUserID = SysContext.getSysContext().getCurrentUserInfo().getId().toString();
			}
			botRelationInfo.setOperatorID(currentUserID);
			botRelationInfo.setDate(new Date());
			botRelationInfo.setSrcEntityID(BOSUuid.read(sourceBillId).getType().toString());
			botRelationInfo.setSrcObjectID(BOSUuid.read(sourceBillId).toString());
			botRelationInfo.setDestEntityID(BOSUuid.read(voucherid.toString()).getType().toString());
			botRelationInfo.setDestObjectID(voucherid.toString());
			if (ctx != null) {
				BOTRelationFactory.getLocalInstance(ctx).addnew(botRelationInfo);
			}else{
				BOTRelationFactory.getRemoteInstance().addnew(botRelationInfo);
			}
	}
}