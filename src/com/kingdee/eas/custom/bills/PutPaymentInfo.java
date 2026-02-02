package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PutPaymentInfo extends AbstractPutPaymentInfo implements Serializable 
{
    public PutPaymentInfo()
    {
        super();
    }
    protected PutPaymentInfo(String pkField)
    {
        super(pkField);
    }
}