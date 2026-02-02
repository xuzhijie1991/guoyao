package com.kingdee.eas.custom.dataacquist.bill;

import java.io.Serializable;

public class BudgetAndExecuteEntryInfo extends AbstractBudgetAndExecuteEntryInfo implements Serializable 
{
    public BudgetAndExecuteEntryInfo()
    {
        super();
    }
    protected BudgetAndExecuteEntryInfo(String pkField)
    {
        super(pkField);
    }
}