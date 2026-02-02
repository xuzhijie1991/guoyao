package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDistributionTaxInInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractDistributionTaxInInfo()
    {
        this("id");
    }
    protected AbstractDistributionTaxInInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.DistributionTaxInEntryCollection());
    }
    /**
     * Object: 收入分布按月汇总（含税） 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.DistributionTaxInEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.DistributionTaxInEntryCollection)get("entrys");
    }
    /**
     * Object:收入分布按月汇总（含税）'s 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object: 收入分布按月汇总（含税） 's 业务编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getBizNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("bizNumber");
    }
    public void setBizNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("bizNumber", item);
    }
    /**
     * Object:收入分布按月汇总（含税）'s 总金额property 
     */
    public java.math.BigDecimal getSumAmount()
    {
        return getBigDecimal("sumAmount");
    }
    public void setSumAmount(java.math.BigDecimal item)
    {
        setBigDecimal("sumAmount", item);
    }
    /**
     * Object:收入分布按月汇总（含税）'s 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.incomeType getIncomeType()
    {
        return com.kingdee.eas.custom.businessbills.incomeType.getEnum(getString("IncomeType"));
    }
    public void setIncomeType(com.kingdee.eas.custom.businessbills.incomeType item)
    {
		if (item != null) {
        setString("IncomeType", item.getValue());
		}
    }
    /**
     * Object:收入分布按月汇总（含税）'s 不含税总金额property 
     */
    public java.math.BigDecimal getSumAmountNoTax()
    {
        return getBigDecimal("sumAmountNoTax");
    }
    public void setSumAmountNoTax(java.math.BigDecimal item)
    {
        setBigDecimal("sumAmountNoTax", item);
    }
    /**
     * Object:收入分布按月汇总（含税）'s 是否最新property 
     */
    public boolean isIsLast()
    {
        return getBoolean("isLast");
    }
    public void setIsLast(boolean item)
    {
        setBoolean("isLast", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("1D1A9545");
    }
}