package com.kingdee.eas.custom.budgetmanaement.reportlog;

import java.io.Serializable;

public class BudgetRunLogInfo extends AbstractBudgetRunLogInfo implements Serializable 
{
    public BudgetRunLogInfo()
    {
        super();
    }
    protected BudgetRunLogInfo(String pkField)
    {
        super(pkField);
    }
}