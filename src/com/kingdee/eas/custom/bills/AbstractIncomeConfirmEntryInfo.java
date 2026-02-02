package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeConfirmEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractIncomeConfirmEntryInfo()
    {
        this("id");
    }
    protected AbstractIncomeConfirmEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.IncomeConfirmInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.IncomeConfirmInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.IncomeConfirmInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 业务编号 property 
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
     * Object: 分录 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getTenant()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("tenant");
    }
    public void setTenant(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("tenant", item);
    }
    /**
     * Object:分录's 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.incomeType getIncomeType()
    {
        return com.kingdee.eas.custom.businessbills.incomeType.getEnum(getString("incomeType"));
    }
    public void setIncomeType(com.kingdee.eas.custom.businessbills.incomeType item)
    {
		if (item != null) {
        setString("incomeType", item.getValue());
		}
    }
    /**
     * Object:分录's 当月确认金额property 
     */
    public java.math.BigDecimal getConfirmAmount()
    {
        return getBigDecimal("confirmAmount");
    }
    public void setConfirmAmount(java.math.BigDecimal item)
    {
        setBigDecimal("confirmAmount", item);
    }
    /**
     * Object: 分录 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:分录's 关联业务编号property 
     */
    public String getProjectName()
    {
        return getString("projectName");
    }
    public void setProjectName(String item)
    {
        setString("projectName", item);
    }
    /**
     * Object:分录's 关联业务编号（推凭证用）property 
     */
    public String getProjectId()
    {
        return getString("projectId");
    }
    public void setProjectId(String item)
    {
        setString("projectId", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("9DA239C2");
    }
}