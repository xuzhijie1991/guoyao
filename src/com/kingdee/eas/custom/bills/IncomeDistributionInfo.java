package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeDistributionInfo extends AbstractIncomeDistributionInfo implements Serializable 
{
    public IncomeDistributionInfo()
    {
        super();
    }
    protected IncomeDistributionInfo(String pkField)
    {
        super(pkField);
    }
}