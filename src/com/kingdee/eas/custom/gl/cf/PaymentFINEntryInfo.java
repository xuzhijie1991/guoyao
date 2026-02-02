package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentFINEntryInfo extends AbstractPaymentFINEntryInfo implements Serializable 
{
    public PaymentFINEntryInfo()
    {
        super();
    }
    protected PaymentFINEntryInfo(String pkField)
    {
        super(pkField);
    }
}