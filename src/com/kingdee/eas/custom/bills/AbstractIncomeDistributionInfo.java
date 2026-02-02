package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeDistributionInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeDistributionInfo()
    {
        this("id");
    }
    protected AbstractIncomeDistributionInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection());
    }
    /**
     * Object: 收入分布 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.IncomeDistributionEntryCollection)get("entrys");
    }
    /**
     * Object:收入分布's 是否生成凭证property 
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
     * Object: 收入分布 's 公司简称 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object: 收入分布 's 业务编号 property 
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
     * Object: 收入分布 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getTenant()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("tenant");
    }
    public void setTenant(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("tenant", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C3D91EB4");
    }
}