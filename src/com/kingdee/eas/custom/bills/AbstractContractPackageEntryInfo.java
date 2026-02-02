package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractPackageEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractPackageEntryInfo()
    {
        this("id");
    }
    protected AbstractContractPackageEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.ContractPackageInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.ContractPackageInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.ContractPackageInfo item)
    {
        put("parent", item);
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
     * Object:分录's 期次property 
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
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("8755AC25");
    }
}