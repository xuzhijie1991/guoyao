package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeSummaryInfo extends AbstractIncomeSummaryInfo implements Serializable 
{
    public IncomeSummaryInfo()
    {
        super();
    }
    protected IncomeSummaryInfo(String pkField)
    {
        super(pkField);
    }
}