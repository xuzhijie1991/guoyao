/**
 * output package name
 */
package com.kingdee.eas.custom.bills.client;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.ormapping.ObjectUuidPK;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.FilterItemInfo;
import com.kingdee.bos.metadata.query.util.CompareType;
import com.kingdee.bos.ui.face.CoreUIObject;
import com.kingdee.eas.basedata.assistant.ISystemStatusCtrol;
import com.kingdee.eas.basedata.assistant.PeriodFactory;
import com.kingdee.eas.basedata.assistant.PeriodInfo;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolFactory;
import com.kingdee.eas.basedata.assistant.SystemStatusCtrolInfo;
import com.kingdee.eas.basedata.master.cssp.SupplierInfo;
import com.kingdee.eas.basedata.org.CompanyOrgUnitInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.common.client.SysContext;
import com.kingdee.eas.custom.basedata.BankAccountInfo;
import com.kingdee.eas.custom.basedata.CostTypeInfo;
import com.kingdee.eas.custom.basedata.PayFundInfo;
import com.kingdee.eas.framework.SystemEnum;
import com.kingdee.util.NumericExceptionSubItem;

/**
 * output class name
 */
public class ReceFilterUI extends AbstractReceFilterUI
{
    private static final Logger logger = CoreUIObject.getLogger(ReceFilterUI.class);
    
    /**
     * output class constructor
     */
    public ReceFilterUI() throws Exception
    {
        super();
    }

    /**
     * output storeFields method
     */
    public void storeFields()
    {
        super.storeFields();
    }

    /**
     * output kDPayAmount_actionPerformed method
     */
    protected void kDPayAmount_actionPerformed(java.awt.event.ActionEvent e) throws Exception
    {
        super.kDPayAmount_actionPerformed(e);
    }

    @Override
    public void onLoad() throws Exception {
    	super.onLoad();
    	PeriodInfo periodInfo = null;;
		try {
			periodInfo = getPeriod();
		} catch (EASBizException e) {
			e.printStackTrace();
		} catch (BOSException e) {
			e.printStackTrace();
		}
		if(periodInfo!=null){
			this.kDPayDate.setValue(convert(Integer.valueOf(periodInfo.getNumber()).toString()));
		}else{
			this.kDPayDate.setValue(null);
		}
    	
    }
    
    @Override
    public FilterInfo getFilterInfo() {
    	FilterInfo filter = new FilterInfo();
    	FilterInfo filterOr = new FilterInfo();
    	
		//添加定位索引
		int conditionIndex = 0;
		//查询条件对应
		StringBuffer markingStr = new StringBuffer("");
		
    	//租金
    	boolean isZj = this.KDZj.getSelected()== 16 ? false: true;
    	//罚息
    	boolean isFx = this.KDFx.getSelected()== 16 ? false: true;
    	//保证金
    	boolean isBzj = this.KDBzj.getSelected()== 16 ? false: true;
    	//留购价
    	boolean isLgj = this.KDLgj.getSelected()== 16 ? false: true;
    	//首付款
    	boolean isSfk = this.KDSfk.getSelected()== 16 ? false: true;
    	//咨询费
    	boolean isZxf = this.KDZxf.getSelected()== 16 ? false: true;
    	//预收
    	boolean isYs = this.KDYs.getSelected()== 16 ? false: true;
    	//手续费
    	boolean isSxf = this.KDSxf.getSelected()== 16 ? false: true;
    	//返利收入
    	boolean isFlsr = this.KDFlsr.getSelected()== 16 ? false: true;
    	//退款
    	boolean isTk = this.KDTk.getSelected()== 16 ? false: true;
    	//网银未认领金额
    	boolean isEBank = this.kDEBank.getSelected()== 16 ? false: true;
    	//或有租金
    	boolean isContingent=this.isContingent.getSelected()==16?false:true;
    	
    	
    	//供应商
    	SupplierInfo supplier = (SupplierInfo) this.kDSupplier.getValue();
//    	//款项类型
//    	CostTypeInfo costType=   (CostTypeInfo)  this.kDCostType.getValue();
    	//付款开始日期
    	Date payDate=(Date) this.kDPayDate.getValue();
    	//付款类型
    	PayFundInfo payInfo=(PayFundInfo) this.kDPayType.getValue();
    	//业务合同编号
    	String bizNumber=this.kDBizNumber.getText();
    	//网银编码
    	String eBankNumber = this.kDENumber.getText();
    	//承租人
    	String tenant = this.kDTenantStr.getText();
    	//实际付款金额
    	BigDecimal amount = this.kDPayAmount.getBigDecimalValue();
    	//银行账户
    	BankAccountInfo accountInfo = (BankAccountInfo) this.kDBankAccount.getValue();
    	if(supplier!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.revObject.id",supplier.getId(),CompareType.EQUALS));
    	}
//    	if(costType!=null){
//    		filter.getFilterItems().add(new FilterItemInfo("entrys.costType.id",costType.getId(),CompareType.EQUALS));
//    	}
    	if(payDate!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bankDate",payDate,CompareType.GREATER_EQUALS));
    	}
    	if(payInfo!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.payFund.id",payInfo.getId(),CompareType.EQUALS));
    	}
    	if(bizNumber!=null&&!"".equals(bizNumber)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bizNumber.number","%"+bizNumber.trim()+"%",CompareType.LIKE));
    	}
    	if(eBankNumber!=null&&!"".equals(eBankNumber)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.eBankNumber","%"+eBankNumber.trim()+"%",CompareType.LIKE));
    	}
    	if(tenant!=null&&!"".equals(tenant)){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bizNumber.tenantStr","%"+tenant.trim()+"%",CompareType.LIKE));
    	}
    	if(amount!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.receiptAmount",amount,CompareType.EQUALS));
    	}
    	if(accountInfo!=null){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.bankAccountName.id",accountInfo.getId(),CompareType.EQUALS));
    	}
    	if(isEBank){
    		filter.getFilterItems().add(new FilterItemInfo("entrys.eNoClaimAmount",BigDecimal.ZERO,CompareType.NOTEQUALS));
    	}
    	//租金
    	if(isZj){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_13",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//罚息
    	if(isFx){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_14",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//保证金
    	if(isBzj){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_2",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//留购价
    	if(isLgj){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_10",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//首付款
    	if(isSfk){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_11",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//咨询费
    	if(isZxf){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_9",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//预收
    	if(isYs){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_15",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//手续费
    	if(isSxf){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_3",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//返利收入
    	if(isFlsr){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_8",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//退款
    	if(isTk){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_16",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	//或有租金
    	if(isContingent){
    		filterOr.getFilterItems().add(new FilterItemInfo("entrys.costType.number","KXLX_17",CompareType.EQUALS));
    		if(conditionIndex == 0){
    			markingStr.append("#"+conditionIndex);
    		}else{
    			markingStr.append(" OR #"+conditionIndex);
    		}
    		conditionIndex++;
    	}
    	
    	filterOr.setMaskString(markingStr.toString());
    	
    	try {
			filter.mergeFilter(filterOr, "AND");
		} catch (BOSException e) {
			e.printStackTrace();
		}
		
    	return filter;
    }
    
    
    /**
	 * 获取当前会计期间
	 * @return 
	 * @throws BOSException
	 * @throws EASBizException
	 */
	public static PeriodInfo getPeriod() throws BOSException, EASBizException{
		try {
			CompanyOrgUnitInfo companyInfo= SysContext.getSysContext().getCurrentFIUnit();//获取当前公司组织
			//CompanyOrgUnitInfo companyInfo = ContextUtil.
			ISystemStatusCtrol iSSC = SystemStatusCtrolFactory.getRemoteInstance();
			String oql = "";
			if(companyInfo==null||(companyInfo!=null&&!companyInfo.getNumber().equals("GKZL"))){
				oql = " where company='"+companyInfo.getId()
				+ "' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
			}else{
				oql = " where company='IBUAAAAAB9LM567U' and systemStatus.name ="+ SystemEnum.GENERALLEDGER_VALUE;
			}
			PeriodInfo currentPeriod = null;
			if(!"".equals(oql)){
				if (iSSC.exists(oql)) {
					SystemStatusCtrolInfo ssc = iSSC.getSystemStatusCtrolInfo(oql);
					if (ssc != null) {
						currentPeriod = ssc.getCurrentPeriod();
						if (currentPeriod != null) {
							currentPeriod = PeriodFactory.getRemoteInstance().getPeriodInfo(new ObjectUuidPK(currentPeriod.getId()));
							//MsgBox.showConfirm2("当前为：会计期间："+currentPeriod+",组织为："+companyInfo.getName()+"的收入确认");
						}
					}
				}
			}else{
				throw new EASBizException(new NumericExceptionSubItem("","获取当前会计期间失败,查询期间oql语句异常"));
			}
			return currentPeriod;
		} catch (Exception e) {
			throw new EASBizException(new NumericExceptionSubItem("","获取当前会计期间失败"+e));
		}
	}
	
	/**
	 * 转换时间格式，将“YYYYMM”类型的字符串转为“YYYY-MM-dd”
	 * 默认为当月的第一天
	 * @param source
	 * @return
	 */
	private static Date convert (String source)
    {
        try
        {
            SimpleDateFormat sdf = new SimpleDateFormat ("yyyyMM");
            SimpleDateFormat sdf2 = new SimpleDateFormat ("yyyy-MM-dd");
            Date date = sdf.parse (source);
            Calendar calendar = Calendar.getInstance ();
            calendar.setTime (date);
            //calendar.add (Calendar.MONTH, 1);
            return calendar.getTime ();
        }
        catch (ParseException e)
        {
            e.printStackTrace ();
        }
        return null;
    }
}