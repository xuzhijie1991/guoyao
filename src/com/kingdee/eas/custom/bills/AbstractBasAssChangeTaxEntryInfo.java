package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBasAssChangeTaxEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractBasAssChangeTaxEntryInfo()
    {
        this("id");
    }
    protected AbstractBasAssChangeTaxEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.BasAssChangeTaxInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.BasAssChangeTaxInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.BasAssChangeTaxInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 计划日期property 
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
     * Object:分录's 计划金额property 
     */
    public java.math.BigDecimal getPlanAmount()
    {
        return getBigDecimal("planAmount");
    }
    public void setPlanAmount(java.math.BigDecimal item)
    {
        setBigDecimal("planAmount", item);
    }
    /**
     * Object:分录's 调整金额property 
     */
    public java.math.BigDecimal getAdjAmount()
    {
        return getBigDecimal("adjAmount");
    }
    public void setAdjAmount(java.math.BigDecimal item)
    {
        setBigDecimal("adjAmount", item);
    }
    /**
     * Object: 分录 's 业务合同编号 property 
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
     * Object: 分录 's 承租人 property 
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
     * Object:分录's 出表资产property 
     */
    public java.util.Date getPacketDate()
    {
        return getDate("packetDate");
    }
    public void setPacketDate(java.util.Date item)
    {
        setDate("packetDate", item);
    }
    /**
     * Object: 分录 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getTenBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("tenBizType");
    }
    public void setTenBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("tenBizType", item);
    }
    /**
     * Object: 分录 's 款项类型 property 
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
     * Object:分录's 调整税金property 
     */
    public java.math.BigDecimal getAdjustTax()
    {
        return getBigDecimal("adjustTax");
    }
    public void setAdjustTax(java.math.BigDecimal item)
    {
        setBigDecimal("adjustTax", item);
    }
    /**
     * Object:分录's 收/付property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayWay()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payWay"));
    }
    public void setPayWay(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payWay", item.getValue());
		}
    }
    /**
     * Object: 分录 's 收付对象 property 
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
     * Object: 分录 's 变更前税率 property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getBefTax()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("befTax");
    }
    public void setBefTax(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("befTax", item);
    }
    /**
     * Object: 分录 's 变更后税率 property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getAftTax()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("aftTax");
    }
    public void setAftTax(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("aftTax", item);
    }
    /**
     * Object:分录's 父数据IDproperty 
     */
    public String getSuperId()
    {
        return getString("superId");
    }
    public void setSuperId(String item)
    {
        setString("superId", item);
    }
    /**
     * Object:分录's 变更前税率%property 
     */
    public java.math.BigDecimal getBefTaxRate()
    {
        return getBigDecimal("befTaxRate");
    }
    public void setBefTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("befTaxRate", item);
    }
    /**
     * Object:分录's 变更后税率%property 
     */
    public java.math.BigDecimal getAftTaxRate()
    {
        return getBigDecimal("aftTaxRate");
    }
    public void setAftTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("aftTaxRate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F51224AB");
    }
}