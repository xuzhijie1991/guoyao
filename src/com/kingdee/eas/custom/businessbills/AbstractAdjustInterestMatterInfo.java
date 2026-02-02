package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAdjustInterestMatterInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractAdjustInterestMatterInfo()
    {
        this("id");
    }
    protected AbstractAdjustInterestMatterInfo(String pkField)
    {
        super(pkField);
        put("FundEntrys", new com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryCollection());
        put("entrys", new com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryCollection());
    }
    /**
     * Object: 调息事项 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterEntryCollection)get("entrys");
    }
    /**
     * Object: 调息事项 's 公司名称 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompanyName()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("companyName");
    }
    public void setCompanyName(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("companyName", item);
    }
    /**
     * Object:调息事项's 生效日期property 
     */
    public java.util.Date getTakeEffectDate()
    {
        return getDate("takeEffectDate");
    }
    public void setTakeEffectDate(java.util.Date item)
    {
        setDate("takeEffectDate", item);
    }
    /**
     * Object: 调息事项 's 生效期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getTakeEffectPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("takeEffectPeriod");
    }
    public void setTakeEffectPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("takeEffectPeriod", item);
    }
    /**
     * Object:调息事项's 合同号property 
     */
    public String getContractNum()
    {
        return getString("contractNum");
    }
    public void setContractNum(String item)
    {
        setString("contractNum", item);
    }
    /**
     * Object:调息事项's 业务类型property 
     */
    public com.kingdee.eas.custom.businessbills.businessType getBusinessType()
    {
        return com.kingdee.eas.custom.businessbills.businessType.getEnum(getString("businessType"));
    }
    public void setBusinessType(com.kingdee.eas.custom.businessbills.businessType item)
    {
		if (item != null) {
        setString("businessType", item.getValue());
		}
    }
    /**
     * Object:调息事项's 起租日期property 
     */
    public java.util.Date getStartDate()
    {
        return getDate("startDate");
    }
    public void setStartDate(java.util.Date item)
    {
        setDate("startDate", item);
    }
    /**
     * Object: 调息事项 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getCustomer()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("customer");
    }
    public void setCustomer(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("customer", item);
    }
    /**
     * Object:调息事项's 下次调息日property 
     */
    public java.util.Date getNextAdjBreathDate()
    {
        return getDate("nextAdjBreathDate");
    }
    public void setNextAdjBreathDate(java.util.Date item)
    {
        setDate("nextAdjBreathDate", item);
    }
    /**
     * Object:调息事项's 调息方式property 
     */
    public String getAdjBreathWay()
    {
        return getString("adjBreathWay");
    }
    public void setAdjBreathWay(String item)
    {
        setString("adjBreathWay", item);
    }
    /**
     * Object:调息事项's 内部收益率property 
     */
    public java.math.BigDecimal getInternalRate()
    {
        return getBigDecimal("internalRate");
    }
    public void setInternalRate(java.math.BigDecimal item)
    {
        setBigDecimal("internalRate", item);
    }
    /**
     * Object:调息事项's 预制凭证号property 
     */
    public String getPreVoucherNum()
    {
        return getString("preVoucherNum");
    }
    public void setPreVoucherNum(String item)
    {
        setString("preVoucherNum", item);
    }
    /**
     * Object:调息事项's 正式凭证号property 
     */
    public String getOffVoucherNum()
    {
        return getString("offVoucherNum");
    }
    public void setOffVoucherNum(String item)
    {
        setString("offVoucherNum", item);
    }
    /**
     * Object:调息事项's 租金差异property 
     */
    public java.math.BigDecimal getRentTotalDifferences()
    {
        return getBigDecimal("rentTotalDifferences");
    }
    public void setRentTotalDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("rentTotalDifferences", item);
    }
    /**
     * Object:调息事项's 利息差异property 
     */
    public java.math.BigDecimal getIntTotalDifferences()
    {
        return getBigDecimal("intTotalDifferences");
    }
    public void setIntTotalDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("intTotalDifferences", item);
    }
    /**
     * Object:调息事项's 税金差异property 
     */
    public java.math.BigDecimal getTaxTotalDifferences()
    {
        return getBigDecimal("taxTotalDifferences");
    }
    public void setTaxTotalDifferences(java.math.BigDecimal item)
    {
        setBigDecimal("taxTotalDifferences", item);
    }
    /**
     * Object: 调息事项 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    /**
     * Object:调息事项's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    /**
     * Object:调息事项's 是否回滚property 
     */
    public boolean isIsRollBack()
    {
        return getBoolean("isRollBack");
    }
    public void setIsRollBack(boolean item)
    {
        setBoolean("isRollBack", item);
    }
    /**
     * Object: 调息事项 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:调息事项's 日志IDproperty 
     */
    public String getLogId()
    {
        return getString("logId");
    }
    public void setLogId(String item)
    {
        setString("logId", item);
    }
    /**
     * Object:调息事项's 接收日期property 
     */
    public java.util.Date getReceDate()
    {
        return getDate("receDate");
    }
    public void setReceDate(java.util.Date item)
    {
        setDate("receDate", item);
    }
    /**
     * Object: 调息事项 's 分录2 property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryCollection getFundEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterFundEntryCollection)get("FundEntrys");
    }
    /**
     * Object:调息事项's 是否调息完成property 
     */
    public boolean isIschange()
    {
        return getBoolean("ischange");
    }
    public void setIschange(boolean item)
    {
        setBoolean("ischange", item);
    }
    /**
     * Object:调息事项's 资产包property 
     */
    public String getContractPackage()
    {
        return getString("contractPackage");
    }
    public void setContractPackage(String item)
    {
        setString("contractPackage", item);
    }
    /**
     * Object:调息事项's 年利率property 
     */
    public java.math.BigDecimal getInterestRate()
    {
        return getBigDecimal("interestRate");
    }
    public void setInterestRate(java.math.BigDecimal item)
    {
        setBigDecimal("interestRate", item);
    }
    /**
     * Object:调息事项's 调息时点property 
     */
    public String getAdjustInterestTime()
    {
        return getString("adjustInterestTime");
    }
    public void setAdjustInterestTime(String item)
    {
        setString("adjustInterestTime", item);
    }
    /**
     * Object:调息事项's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    /**
     * Object:调息事项's 调息流程号property 
     */
    public String getFlowUnid()
    {
        return getString("flowUnid");
    }
    public void setFlowUnid(String item)
    {
        setString("flowUnid", item);
    }
    /**
     * Object:调息事项's 调息流程批次号property 
     */
    public String getFlowBatch()
    {
        return getString("flowBatch");
    }
    public void setFlowBatch(String item)
    {
        setString("flowBatch", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F21DB1E1");
    }
}