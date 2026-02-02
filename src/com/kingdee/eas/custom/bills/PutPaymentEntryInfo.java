package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PutPaymentEntryInfo extends AbstractPutPaymentEntryInfo implements Serializable 
{
    public PutPaymentEntryInfo()
    {
        super();
    }
    protected PutPaymentEntryInfo(String pkField)
    {
        super(pkField);
    }
}