package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRentManageInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRentManageInfo()
    {
        this("id");
    }
    protected AbstractRentManageInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:起租管理's 预制凭证号property 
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
     * Object:起租管理's 正式凭证号property 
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
     * Object:起租管理's 合同号property 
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
     * Object:起租管理's 起租日期property 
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
     * Object:起租管理's 合同金额property 
     */
    public java.math.BigDecimal getContractMoney()
    {
        return getBigDecimal("contractMoney");
    }
    public void setContractMoney(java.math.BigDecimal item)
    {
        setBigDecimal("contractMoney", item);
    }
    /**
     * Object:起租管理's 租金总额property 
     */
    public java.math.BigDecimal getRentalAmount()
    {
        return getBigDecimal("rentalAmount");
    }
    public void setRentalAmount(java.math.BigDecimal item)
    {
        setBigDecimal("rentalAmount", item);
    }
    /**
     * Object:起租管理's 手续费property 
     */
    public java.math.BigDecimal getServiceFee()
    {
        return getBigDecimal("serviceFee");
    }
    public void setServiceFee(java.math.BigDecimal item)
    {
        setBigDecimal("serviceFee", item);
    }
    /**
     * Object:起租管理's 咨询费property 
     */
    public java.math.BigDecimal getConsultFee()
    {
        return getBigDecimal("consultFee");
    }
    public void setConsultFee(java.math.BigDecimal item)
    {
        setBigDecimal("consultFee", item);
    }
    /**
     * Object:起租管理's 保险费property 
     */
    public java.math.BigDecimal getInsuranceFee()
    {
        return getBigDecimal("insuranceFee");
    }
    public void setInsuranceFee(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceFee", item);
    }
    /**
     * Object:起租管理's 首付款property 
     */
    public java.math.BigDecimal getInitialPayment()
    {
        return getBigDecimal("initialPayment");
    }
    public void setInitialPayment(java.math.BigDecimal item)
    {
        setBigDecimal("initialPayment", item);
    }
    /**
     * Object:起租管理's 保证金property 
     */
    public java.math.BigDecimal getCashDeposit()
    {
        return getBigDecimal("cashDeposit");
    }
    public void setCashDeposit(java.math.BigDecimal item)
    {
        setBigDecimal("cashDeposit", item);
    }
    /**
     * Object:起租管理's 起租日property 
     */
    public java.util.Date getBeginDate()
    {
        return getDate("beginDate");
    }
    public void setBeginDate(java.util.Date item)
    {
        setDate("beginDate", item);
    }
    /**
     * Object:起租管理's 到期日property 
     */
    public java.util.Date getEndDate()
    {
        return getDate("endDate");
    }
    public void setEndDate(java.util.Date item)
    {
        setDate("endDate", item);
    }
    /**
     * Object:起租管理's 账面金额property 
     */
    public java.math.BigDecimal getPaperAmount()
    {
        return getBigDecimal("paperAmount");
    }
    public void setPaperAmount(java.math.BigDecimal item)
    {
        setBigDecimal("paperAmount", item);
    }
    /**
     * Object:起租管理's 目标金额property 
     */
    public java.math.BigDecimal getTargetAmount()
    {
        return getBigDecimal("targetAmount");
    }
    public void setTargetAmount(java.math.BigDecimal item)
    {
        setBigDecimal("targetAmount", item);
    }
    /**
     * Object: 起租管理 's 承租人 property 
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
     * Object: 起租管理 's 公司编码 property 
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
     * Object: 起租管理 's 期间 property 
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
     * Object: 起租管理 's 业务合同编号 property 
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
     * Object:起租管理's 来源系统property 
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
        return new BOSObjectType("D54BA4A5");
    }
}