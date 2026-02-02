package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ContractPackageEntryInfo extends AbstractContractPackageEntryInfo implements Serializable 
{
    public ContractPackageEntryInfo()
    {
        super();
    }
    protected ContractPackageEntryInfo(String pkField)
    {
        super(pkField);
    }
}