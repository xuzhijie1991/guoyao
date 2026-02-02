package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class ReceiptPrintingBillInfo extends AbstractReceiptPrintingBillInfo implements Serializable 
{
    public ReceiptPrintingBillInfo()
    {
        super();
    }
    protected ReceiptPrintingBillInfo(String pkField)
    {
        super(pkField);
    }
}