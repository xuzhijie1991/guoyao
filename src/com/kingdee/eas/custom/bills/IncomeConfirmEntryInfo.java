package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeConfirmEntryInfo extends AbstractIncomeConfirmEntryInfo implements Serializable 
{
    public IncomeConfirmEntryInfo()
    {
        super();
    }
    protected IncomeConfirmEntryInfo(String pkField)
    {
        super(pkField);
    }
}