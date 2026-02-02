package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeCalculateInfo extends AbstractIncomeCalculateInfo implements Serializable 
{
    public IncomeCalculateInfo()
    {
        super();
    }
    protected IncomeCalculateInfo(String pkField)
    {
        super(pkField);
    }
}