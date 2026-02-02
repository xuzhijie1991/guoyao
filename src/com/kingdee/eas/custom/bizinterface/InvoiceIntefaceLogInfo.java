package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;

public class InvoiceIntefaceLogInfo extends AbstractInvoiceIntefaceLogInfo implements Serializable 
{
    public InvoiceIntefaceLogInfo()
    {
        super();
    }
    protected InvoiceIntefaceLogInfo(String pkField)
    {
        super(pkField);
    }
}