package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class MarginDeductionEntryInfo extends AbstractMarginDeductionEntryInfo implements Serializable 
{
    public MarginDeductionEntryInfo()
    {
        super();
    }
    protected MarginDeductionEntryInfo(String pkField)
    {
        super(pkField);
    }
}