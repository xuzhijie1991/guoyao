package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractChangeManageOtherEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractChangeManageOtherEntryInfo()
    {
        this("id");
    }
    protected AbstractChangeManageOtherEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 其它资料分录 's null property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ChangeManageInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:其它资料分录's 期间property 
     */
    public String getPeriod()
    {
        return getString("period");
    }
    public void setPeriod(String item)
    {
        setString("period", item);
    }
    /**
     * Object:其它资料分录's 税后利息收入property 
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
     * Object:其它资料分录's 税后手续费收入property 
     */
    public java.math.BigDecimal getNoTaxCharge()
    {
        return getBigDecimal("noTaxCharge");
    }
    public void setNoTaxCharge(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxCharge", item);
    }
    /**
     * Object:其它资料分录's 税后咨询费收入property 
     */
    public java.math.BigDecimal getNoTaxConsult()
    {
        return getBigDecimal("noTaxConsult");
    }
    public void setNoTaxConsult(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxConsult", item);
    }
    /**
     * Object:其它资料分录's 税后利息收入（预算）property 
     */
    public java.math.BigDecimal getNoTaxInterestPlan()
    {
        return getBigDecimal("noTaxInterestPlan");
    }
    public void setNoTaxInterestPlan(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterestPlan", item);
    }
    /**
     * Object:其它资料分录's 税后手续费收入（预算）property 
     */
    public java.math.BigDecimal getNoTaxChargePlan()
    {
        return getBigDecimal("noTaxChargePlan");
    }
    public void setNoTaxChargePlan(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxChargePlan", item);
    }
    /**
     * Object:其它资料分录's 税收咨询费收入（预算）property 
     */
    public java.math.BigDecimal getNoTaxConsultPlan()
    {
        return getBigDecimal("noTaxConsultPlan");
    }
    public void setNoTaxConsultPlan(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxConsultPlan", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("700F467E");
    }
}