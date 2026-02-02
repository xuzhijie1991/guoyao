package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ConfirmIncomeInfo extends AbstractConfirmIncomeInfo implements Serializable 
{
    public ConfirmIncomeInfo()
    {
        super();
    }
    protected ConfirmIncomeInfo(String pkField)
    {
        super(pkField);
    }
}