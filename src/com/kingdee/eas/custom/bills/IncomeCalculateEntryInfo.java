package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeCalculateEntryInfo extends AbstractIncomeCalculateEntryInfo implements Serializable 
{
    public IncomeCalculateEntryInfo()
    {
        super();
    }
    protected IncomeCalculateEntryInfo(String pkField)
    {
        super(pkField);
    }
}