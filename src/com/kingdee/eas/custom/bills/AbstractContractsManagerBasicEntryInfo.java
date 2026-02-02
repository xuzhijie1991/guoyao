package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractsManagerBasicEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractsManagerBasicEntryInfo()
    {
        this("id");
    }
    protected AbstractContractsManagerBasicEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 基础资产分录 's null property 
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
     * Object:基础资产分录's 收/付property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getRecPay()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("recPay"));
    }
    public void setRecPay(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("recPay", item.getValue());
		}
    }
    /**
     * Object:基础资产分录's 款项类型property 
     */
    public com.kingdee.eas.custom.businessbills.PaymentTypeEnum getCostType()
    {
        return com.kingdee.eas.custom.businessbills.PaymentTypeEnum.getEnum(getString("costType"));
    }
    public void setCostType(com.kingdee.eas.custom.businessbills.PaymentTypeEnum item)
    {
		if (item != null) {
        setString("costType", item.getValue());
		}
    }
    /**
     * Object: 基础资产分录 's 收付对象 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObject()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObject");
    }
    public void setRevObject(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObject", item);
    }
    /**
     * Object:基础资产分录's 税率property 
     */
    public java.math.BigDecimal getTaxRate()
    {
        return getBigDecimal("taxRate");
    }
    public void setTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("taxRate", item);
    }
    /**
     * Object:基础资产分录's 计划日期property 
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
     * Object:基础资产分录's 计划金额property 
     */
    public java.math.BigDecimal getPlanAmount()
    {
        return getBigDecimal("planAmount");
    }
    public void setPlanAmount(java.math.BigDecimal item)
    {
        setBigDecimal("planAmount", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("1AB365B7");
    }
}