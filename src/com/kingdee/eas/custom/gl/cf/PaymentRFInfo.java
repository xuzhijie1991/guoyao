package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentRFInfo extends AbstractPaymentRFInfo implements Serializable 
{
    public PaymentRFInfo()
    {
        super();
    }
    protected PaymentRFInfo(String pkField)
    {
        super(pkField);
    }
}