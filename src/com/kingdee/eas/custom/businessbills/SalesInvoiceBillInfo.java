package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class SalesInvoiceBillInfo extends AbstractSalesInvoiceBillInfo implements Serializable 
{
    public SalesInvoiceBillInfo()
    {
        super();
    }
    protected SalesInvoiceBillInfo(String pkField)
    {
        super(pkField);
    }
}