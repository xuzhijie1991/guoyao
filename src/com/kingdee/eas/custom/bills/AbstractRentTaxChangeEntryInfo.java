package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRentTaxChangeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractRentTaxChangeEntryInfo()
    {
        this("id");
    }
    protected AbstractRentTaxChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.RentTaxChangeInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.RentTaxChangeInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.RentTaxChangeInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 租金期次property 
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
     * Object:分录's 应收日期property 
     */
    public java.util.Date getAppDate()
    {
        return getDate("appDate");
    }
    public void setAppDate(java.util.Date item)
    {
        setDate("appDate", item);
    }
    /**
     * Object:分录's 应收租金property 
     */
    public java.math.BigDecimal getAppRent()
    {
        return getBigDecimal("appRent");
    }
    public void setAppRent(java.math.BigDecimal item)
    {
        setBigDecimal("appRent", item);
    }
    /**
     * Object:分录's 应收本金property 
     */
    public java.math.BigDecimal getAppPrincipal()
    {
        return getBigDecimal("appPrincipal");
    }
    public void setAppPrincipal(java.math.BigDecimal item)
    {
        setBigDecimal("appPrincipal", item);
    }
    /**
     * Object:分录's 应收利息property 
     */
    public java.math.BigDecimal getAppInterest()
    {
        return getBigDecimal("appInterest");
    }
    public void setAppInterest(java.math.BigDecimal item)
    {
        setBigDecimal("appInterest", item);
    }
    /**
     * Object:分录's 变更前本金未开税金property 
     */
    public java.math.BigDecimal getBefPriNotOpenTax()
    {
        return getBigDecimal("befPriNotOpenTax");
    }
    public void setBefPriNotOpenTax(java.math.BigDecimal item)
    {
        setBigDecimal("befPriNotOpenTax", item);
    }
    /**
     * Object:分录's 变更前利息未开税金property 
     */
    public java.math.BigDecimal getBefIntNotOpenTax()
    {
        return getBigDecimal("befIntNotOpenTax");
    }
    public void setBefIntNotOpenTax(java.math.BigDecimal item)
    {
        setBigDecimal("befIntNotOpenTax", item);
    }
    /**
     * Object:分录's 变更本金税金property 
     */
    public java.math.BigDecimal getChangePriTax()
    {
        return getBigDecimal("changePriTax");
    }
    public void setChangePriTax(java.math.BigDecimal item)
    {
        setBigDecimal("changePriTax", item);
    }
    /**
     * Object:分录's 变更利息税金property 
     */
    public java.math.BigDecimal getChangeIntTax()
    {
        return getBigDecimal("changeIntTax");
    }
    public void setChangeIntTax(java.math.BigDecimal item)
    {
        setBigDecimal("changeIntTax", item);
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
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("TenBizType");
    }
    public void setTenBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("TenBizType", item);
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
        return new BOSObjectType("6FE77177");
    }
}