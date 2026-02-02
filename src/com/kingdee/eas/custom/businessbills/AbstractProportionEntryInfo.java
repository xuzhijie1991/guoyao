package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractProportionEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractProportionEntryInfo()
    {
        this("id");
    }
    protected AbstractProportionEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.ProportionInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ProportionInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ProportionInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 客户名称 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getCustomer()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("customer");
    }
    public void setCustomer(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("customer", item);
    }
    /**
     * Object:分录's 计提金额property 
     */
    public java.math.BigDecimal getProvisionAmount()
    {
        return getBigDecimal("provisionAmount");
    }
    public void setProvisionAmount(java.math.BigDecimal item)
    {
        setBigDecimal("provisionAmount", item);
    }
    /**
     * Object:分录's 生息资产金额 property 
     */
    public java.math.BigDecimal getAssetAmount()
    {
        return getBigDecimal("assetAmount");
    }
    public void setAssetAmount(java.math.BigDecimal item)
    {
        setBigDecimal("assetAmount", item);
    }
    /**
     * Object: 分录 's 五级分类 property 
     */
    public com.kingdee.eas.custom.basedata.ProvisionRatioInfo getPyatyiClassify()
    {
        return (com.kingdee.eas.custom.basedata.ProvisionRatioInfo)get("pyatyiClassify");
    }
    public void setPyatyiClassify(com.kingdee.eas.custom.basedata.ProvisionRatioInfo item)
    {
        put("pyatyiClassify", item);
    }
    /**
     * Object:分录's 计提比例property 
     */
    public java.math.BigDecimal getProvisionRatio()
    {
        return getBigDecimal("provisionRatio");
    }
    public void setProvisionRatio(java.math.BigDecimal item)
    {
        setBigDecimal("provisionRatio", item);
    }
    /**
     * Object: 分录 's 合同号 property 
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
        return new BOSObjectType("BCA525B1");
    }
}