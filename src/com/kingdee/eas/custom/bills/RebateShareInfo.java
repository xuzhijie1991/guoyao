package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class RebateShareInfo extends AbstractRebateShareInfo implements Serializable 
{
    public RebateShareInfo()
    {
        super();
    }
    protected RebateShareInfo(String pkField)
    {
        super(pkField);
    }
}