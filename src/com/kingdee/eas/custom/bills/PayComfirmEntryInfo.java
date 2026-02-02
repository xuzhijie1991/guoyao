package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PayComfirmEntryInfo extends AbstractPayComfirmEntryInfo implements Serializable 
{
    public PayComfirmEntryInfo()
    {
        super();
    }
    protected PayComfirmEntryInfo(String pkField)
    {
        super(pkField);
    }
}