package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class TenantContractCashEntryInfo extends AbstractTenantContractCashEntryInfo implements Serializable 
{
    public TenantContractCashEntryInfo()
    {
        super();
    }
    protected TenantContractCashEntryInfo(String pkField)
    {
        super(pkField);
    }
}