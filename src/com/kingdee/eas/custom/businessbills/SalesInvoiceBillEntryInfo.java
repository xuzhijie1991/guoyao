package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class SalesInvoiceBillEntryInfo extends AbstractSalesInvoiceBillEntryInfo implements Serializable 
{
    public SalesInvoiceBillEntryInfo()
    {
        super();
    }
    protected SalesInvoiceBillEntryInfo(String pkField)
    {
        super(pkField);
    }
}