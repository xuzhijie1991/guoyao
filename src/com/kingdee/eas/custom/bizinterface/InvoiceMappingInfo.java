package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;

public class InvoiceMappingInfo extends AbstractInvoiceMappingInfo implements Serializable 
{
    public InvoiceMappingInfo()
    {
        super();
    }
    protected InvoiceMappingInfo(String pkField)
    {
        super(pkField);
    }
}