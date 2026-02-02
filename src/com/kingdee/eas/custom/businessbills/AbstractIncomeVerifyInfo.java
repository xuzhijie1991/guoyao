package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeVerifyInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeVerifyInfo()
    {
        this("id");
    }
    protected AbstractIncomeVerifyInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收入确认's 确认日期property 
     */
    public java.util.Date getVerifyDate()
    {
        return getDate("verifyDate");
    }
    public void setVerifyDate(java.util.Date item)
    {
        setDate("verifyDate", item);
    }
    /**
     * Object: 收入确认 's 会计期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getFiscalPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("fiscalPeriod");
    }
    public void setFiscalPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("fiscalPeriod", item);
    }
    /**
     * Object:收入确认's 业务合同编号property 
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
     * Object: 收入确认 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getLessee()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("lessee");
    }
    public void setLessee(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("lessee", item);
    }
    /**
     * Object:收入确认's 期次property 
     */
    public String getIssue()
    {
        return getString("issue");
    }
    public void setIssue(String item)
    {
        setString("issue", item);
    }
    /**
     * Object:收入确认's 业务类型property 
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
     * Object:收入确认's 收入金额property 
     */
    public java.math.BigDecimal getIncomeAmount()
    {
        return getBigDecimal("incomeAmount");
    }
    public void setIncomeAmount(java.math.BigDecimal item)
    {
        setBigDecimal("incomeAmount", item);
    }
    /**
     * Object:收入确认's 预制凭证号property 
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
     * Object:收入确认's 正式凭证号property 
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
     * Object:收入确认's 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.PaymentTypeEnum getIncomeType()
    {
        return com.kingdee.eas.custom.businessbills.PaymentTypeEnum.getEnum(getString("incomeType"));
    }
    public void setIncomeType(com.kingdee.eas.custom.businessbills.PaymentTypeEnum item)
    {
		if (item != null) {
        setString("incomeType", item.getValue());
		}
    }
    /**
     * Object: 收入确认 's 公司编码 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object: 收入确认 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContract()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contract");
    }
    public void setContract(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contract", item);
    }
    /**
     * Object:收入确认's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("EA4A3469");
    }
}