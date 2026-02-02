package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class IncomeSummaryEntryInfo extends AbstractIncomeSummaryEntryInfo implements Serializable 
{
    public IncomeSummaryEntryInfo()
    {
        super();
    }
    protected IncomeSummaryEntryInfo(String pkField)
    {
        super(pkField);
    }
}