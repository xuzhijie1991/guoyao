package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantContractCashEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTenantContractCashEntryInfo()
    {
        this("id");
    }
    protected AbstractTenantContractCashEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 现金流分录 's null property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:现金流分录's 计划日期property 
     */
    public java.util.Date getPlanDate()
    {
        return getDate("planDate");
    }
    public void setPlanDate(java.util.Date item)
    {
        setDate("planDate", item);
    }
    /**
     * Object:现金流分录's 流入量property 
     */
    public java.math.BigDecimal getInCash()
    {
        return getBigDecimal("inCash");
    }
    public void setInCash(java.math.BigDecimal item)
    {
        setBigDecimal("inCash", item);
    }
    /**
     * Object:现金流分录's 流入量清单property 
     */
    public String getInCashDetail()
    {
        return getString("inCashDetail");
    }
    public void setInCashDetail(String item)
    {
        setString("inCashDetail", item);
    }
    /**
     * Object:现金流分录's 流出量property 
     */
    public java.math.BigDecimal getOutCash()
    {
        return getBigDecimal("outCash");
    }
    public void setOutCash(java.math.BigDecimal item)
    {
        setBigDecimal("outCash", item);
    }
    /**
     * Object:现金流分录's 流出量清单property 
     */
    public String getOutCashDetail()
    {
        return getString("outCashDetail");
    }
    public void setOutCashDetail(String item)
    {
        setString("outCashDetail", item);
    }
    /**
     * Object:现金流分录's 净流量property 
     */
    public java.math.BigDecimal getCash()
    {
        return getBigDecimal("cash");
    }
    public void setCash(java.math.BigDecimal item)
    {
        setBigDecimal("cash", item);
    }
    /**
     * Object:现金流分录's 款项类型property 
     */
    public com.kingdee.eas.custom.businessbills.PaymentTypeEnum getFundType()
    {
        return com.kingdee.eas.custom.businessbills.PaymentTypeEnum.getEnum(getString("fundType"));
    }
    public void setFundType(com.kingdee.eas.custom.businessbills.PaymentTypeEnum item)
    {
		if (item != null) {
        setString("fundType", item.getValue());
		}
    }
    /**
     * Object:现金流分录's 期次property 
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
     * Object:现金流分录's 金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    /**
     * Object: 现金流分录 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costType");
    }
    public void setCostType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costType", item);
    }
    /**
     * Object:现金流分录's 计划IDproperty 
     */
    public String getPlanid()
    {
        return getString("planid");
    }
    public void setPlanid(String item)
    {
        setString("planid", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("06CDC13C");
    }
}