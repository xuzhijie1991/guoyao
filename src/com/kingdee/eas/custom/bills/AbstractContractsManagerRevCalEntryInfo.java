package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractsManagerRevCalEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractsManagerRevCalEntryInfo()
    {
        this("id");
    }
    protected AbstractContractsManagerRevCalEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 收入分布分录 's null property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.ContractsManagerInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 收入分布分录 's 期间 property 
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
     * Object:收入分布分录's 去税后月利息property 
     */
    public java.math.BigDecimal getNoTaxInterest()
    {
        return getBigDecimal("noTaxInterest");
    }
    public void setNoTaxInterest(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterest", item);
    }
    /**
     * Object:收入分布分录's 税后手续费收入property 
     */
    public java.math.BigDecimal getNoTaxHandFee()
    {
        return getBigDecimal("noTaxHandFee");
    }
    public void setNoTaxHandFee(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxHandFee", item);
    }
    /**
     * Object:收入分布分录's 税后咨询费收入property 
     */
    public java.math.BigDecimal getNoTaxConsultFee()
    {
        return getBigDecimal("noTaxConsultFee");
    }
    public void setNoTaxConsultFee(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxConsultFee", item);
    }
    /**
     * Object:收入分布分录's 税后利息收入(预算)property 
     */
    public java.math.BigDecimal getNoTaxAccrualBud()
    {
        return getBigDecimal("noTaxAccrualBud");
    }
    public void setNoTaxAccrualBud(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxAccrualBud", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("8306F894");
    }
}