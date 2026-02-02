package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class TenantContractEntryInfo extends AbstractTenantContractEntryInfo implements Serializable 
{
    public TenantContractEntryInfo()
    {
        super();
    }
    protected TenantContractEntryInfo(String pkField)
    {
        super(pkField);
    }
}