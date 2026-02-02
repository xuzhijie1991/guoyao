package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAdjustInterestMatterFundEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractAdjustInterestMatterFundEntryInfo()
    {
        this("id");
    }
    protected AbstractAdjustInterestMatterFundEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录2 's null property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录2's 调息前版本property 
     */
    public String getVersionBefore()
    {
        return getString("versionBefore");
    }
    public void setVersionBefore(String item)
    {
        setString("versionBefore", item);
    }
    /**
     * Object:分录2's 计划 idproperty 
     */
    public String getPlanId()
    {
        return getString("planId");
    }
    public void setPlanId(String item)
    {
        setString("planId", item);
    }
    /**
     * Object: 分录2 's 费用类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getFeeType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("feeType");
    }
    public void setFeeType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("feeType", item);
    }
    /**
     * Object:分录2's 收付方向property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayType()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payType"));
    }
    public void setPayType(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payType", item.getValue());
		}
    }
    /**
     * Object:分录2's 收付对象编号property 
     */
    public String getRevObjectId()
    {
        return getString("revObjectId");
    }
    public void setRevObjectId(String item)
    {
        setString("revObjectId", item);
    }
    /**
     * Object:分录2's 调息前资金property 
     */
    public java.math.BigDecimal getForeFundAmt()
    {
        return getBigDecimal("foreFundAmt");
    }
    public void setForeFundAmt(java.math.BigDecimal item)
    {
        setBigDecimal("foreFundAmt", item);
    }
    /**
     * Object:分录2's 调整前日期property 
     */
    public java.util.Date getBeforeDate()
    {
        return getDate("beforeDate");
    }
    public void setBeforeDate(java.util.Date item)
    {
        setDate("beforeDate", item);
    }
    /**
     * Object:分录2's 调整后日期property 
     */
    public java.util.Date getAfterDate()
    {
        return getDate("afterDate");
    }
    public void setAfterDate(java.util.Date item)
    {
        setDate("afterDate", item);
    }
    /**
     * Object:分录2's 调整后资金property 
     */
    public java.math.BigDecimal getAfterAmt()
    {
        return getBigDecimal("afterAmt");
    }
    public void setAfterAmt(java.math.BigDecimal item)
    {
        setBigDecimal("afterAmt", item);
    }
    /**
     * Object: 分录2 's 收付对象名称 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObjectName()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObjectName");
    }
    public void setRevObjectName(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObjectName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0877E3CC");
    }
}