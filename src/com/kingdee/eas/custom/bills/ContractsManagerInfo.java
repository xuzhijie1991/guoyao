package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ContractsManagerInfo extends AbstractContractsManagerInfo implements Serializable 
{
    public ContractsManagerInfo()
    {
        super();
    }
    protected ContractsManagerInfo(String pkField)
    {
        super(pkField);
    }
}