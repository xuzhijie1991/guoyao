package com.kingdee.eas.custom.dataacquist.bill;

import java.io.Serializable;

public class BudgetAndExecuteInfo extends AbstractBudgetAndExecuteInfo implements Serializable 
{
    public BudgetAndExecuteInfo()
    {
        super();
    }
    protected BudgetAndExecuteInfo(String pkField)
    {
        super(pkField);
    }
}