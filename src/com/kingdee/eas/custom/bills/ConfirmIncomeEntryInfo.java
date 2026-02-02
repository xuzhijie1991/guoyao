package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ConfirmIncomeEntryInfo extends AbstractConfirmIncomeEntryInfo implements Serializable 
{
    public ConfirmIncomeEntryInfo()
    {
        super();
    }
    protected ConfirmIncomeEntryInfo(String pkField)
    {
        super(pkField);
    }
}