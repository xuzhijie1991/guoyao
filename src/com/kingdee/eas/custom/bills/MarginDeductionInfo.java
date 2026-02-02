package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class MarginDeductionInfo extends AbstractMarginDeductionInfo implements Serializable 
{
    public MarginDeductionInfo()
    {
        super();
    }
    protected MarginDeductionInfo(String pkField)
    {
        super(pkField);
    }
}