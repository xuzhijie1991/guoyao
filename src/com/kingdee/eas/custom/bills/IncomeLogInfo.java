package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeLogInfo extends AbstractIncomeLogInfo implements Serializable 
{
    public IncomeLogInfo()
    {
        super();
    }
    protected IncomeLogInfo(String pkField)
    {
        super(pkField);
    }
}