package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractPackageRentCountInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractPackageRentCountInfo()
    {
        this("id");
    }
    protected AbstractContractPackageRentCountInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金合计 's null property 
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
     * Object:租金合计's 封包租金合计property 
     */
    public java.math.BigDecimal getPacRentCount()
    {
        return getBigDecimal("pacRentCount");
    }
    public void setPacRentCount(java.math.BigDecimal item)
    {
        setBigDecimal("pacRentCount", item);
    }
    /**
     * Object:租金合计's 封包本金合计property 
     */
    public java.math.BigDecimal getPacPrinCount()
    {
        return getBigDecimal("pacPrinCount");
    }
    public void setPacPrinCount(java.math.BigDecimal item)
    {
        setBigDecimal("pacPrinCount", item);
    }
    /**
     * Object: 租金合计 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F277B389");
    }
}