package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentCAPEntryInfo extends AbstractPaymentCAPEntryInfo implements Serializable 
{
    public PaymentCAPEntryInfo()
    {
        super();
    }
    protected PaymentCAPEntryInfo(String pkField)
    {
        super(pkField);
    }
}