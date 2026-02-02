package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeDistributionEntryInfo extends AbstractIncomeDistributionEntryInfo implements Serializable 
{
    public IncomeDistributionEntryInfo()
    {
        super();
    }
    protected IncomeDistributionEntryInfo(String pkField)
    {
        super(pkField);
    }
}