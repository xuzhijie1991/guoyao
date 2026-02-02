package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentCAPInfo extends AbstractPaymentCAPInfo implements Serializable 
{
    public PaymentCAPInfo()
    {
        super();
    }
    protected PaymentCAPInfo(String pkField)
    {
        super(pkField);
    }
}