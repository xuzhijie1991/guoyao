package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class PaymentRFEntryInfo extends AbstractPaymentRFEntryInfo implements Serializable 
{
    public PaymentRFEntryInfo()
    {
        super();
    }
    protected PaymentRFEntryInfo(String pkField)
    {
        super(pkField);
    }
}