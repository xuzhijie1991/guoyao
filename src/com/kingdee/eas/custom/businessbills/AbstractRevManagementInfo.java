package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRevManagementInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRevManagementInfo()
    {
        this("id");
    }
    protected AbstractRevManagementInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收付款管理's 银行流水号property 
     */
    public String getBankCash()
    {
        return getString("bankCash");
    }
    public void setBankCash(String item)
    {
        setString("bankCash", item);
    }
    /**
     * Object:收付款管理's 合同号property 
     */
    public String getContractNumber()
    {
        return getString("contractNumber");
    }
    public void setContractNumber(String item)
    {
        setString("contractNumber", item);
    }
    /**
     * Object:收付款管理's 银行property 
     */
    public String getRevBank()
    {
        return getString("revBank");
    }
    public void setRevBank(String item)
    {
        setString("revBank", item);
    }
    /**
     * Object:收付款管理's 账号property 
     */
    public String getRevAccount()
    {
        return getString("revAccount");
    }
    public void setRevAccount(String item)
    {
        setString("revAccount", item);
    }
    /**
     * Object:收付款管理's 金额property 
     */
    public java.math.BigDecimal getTaxAmount()
    {
        return getBigDecimal("taxAmount");
    }
    public void setTaxAmount(java.math.BigDecimal item)
    {
        setBigDecimal("taxAmount", item);
    }
    /**
     * Object:收付款管理's 预制凭证号property 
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
     * Object:收付款管理's 正式凭证号property 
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
     * Object:收付款管理's 收付方向property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getRevDirection()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("revDirection"));
    }
    public void setRevDirection(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("revDirection", item.getValue());
		}
    }
    /**
     * Object:收付款管理's 款项类型property 
     */
    public com.kingdee.eas.custom.businessbills.PaymentTypeEnum getPaymentType()
    {
        return com.kingdee.eas.custom.businessbills.PaymentTypeEnum.getEnum(getString("paymentType"));
    }
    public void setPaymentType(com.kingdee.eas.custom.businessbills.PaymentTypeEnum item)
    {
		if (item != null) {
        setString("paymentType", item.getValue());
		}
    }
    /**
     * Object:收付款管理's 期次property 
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
     * Object: 收付款管理 's 对方公司 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getCusOrSup()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("CusOrSup");
    }
    public void setCusOrSup(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("CusOrSup", item);
    }
    /**
     * Object: 收付款管理 's 会计期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("period");
    }
    public void setPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("period", item);
    }
    /**
     * Object: 收付款管理 's 公司编码 property 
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
     * Object: 收付款管理 's 银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBank()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bank");
    }
    public void setBank(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bank", item);
    }
    /**
     * Object: 收付款管理 's 账号 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccount()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("account");
    }
    public void setAccount(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("account", item);
    }
    /**
     * Object: 收付款管理 's 业务合同编号 property 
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
     * Object:收付款管理's 来源系统property 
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
        return new BOSObjectType("13DF393F");
    }
}