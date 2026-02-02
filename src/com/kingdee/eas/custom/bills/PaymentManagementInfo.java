package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PaymentManagementInfo extends AbstractPaymentManagementInfo implements Serializable 
{
    public PaymentManagementInfo()
    {
        super();
    }
    protected PaymentManagementInfo(String pkField)
    {
        super(pkField);
    }
}