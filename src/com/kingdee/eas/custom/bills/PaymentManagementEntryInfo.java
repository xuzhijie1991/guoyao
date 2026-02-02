package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PaymentManagementEntryInfo extends AbstractPaymentManagementEntryInfo implements Serializable 
{
    public PaymentManagementEntryInfo()
    {
        super();
    }
    protected PaymentManagementEntryInfo(String pkField)
    {
        super(pkField);
    }
}