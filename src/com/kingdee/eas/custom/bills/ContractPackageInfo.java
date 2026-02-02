package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ContractPackageInfo extends AbstractContractPackageInfo implements Serializable 
{
    public ContractPackageInfo()
    {
        super();
    }
    protected ContractPackageInfo(String pkField)
    {
        super(pkField);
    }
}