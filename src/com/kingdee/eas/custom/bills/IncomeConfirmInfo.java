package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeConfirmInfo extends AbstractIncomeConfirmInfo implements Serializable 
{
    public IncomeConfirmInfo()
    {
        super();
    }
    protected IncomeConfirmInfo(String pkField)
    {
        super(pkField);
    }
}