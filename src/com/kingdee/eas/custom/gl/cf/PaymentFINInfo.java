package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentFINInfo extends AbstractPaymentFINInfo implements Serializable 
{
    public PaymentFINInfo()
    {
        super();
    }
    protected PaymentFINInfo(String pkField)
    {
        super(pkField);
    }
}