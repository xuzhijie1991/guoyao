package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PayComfirmInfo extends AbstractPayComfirmInfo implements Serializable 
{
    public PayComfirmInfo()
    {
        super();
    }
    protected PayComfirmInfo(String pkField)
    {
        super(pkField);
    }
}