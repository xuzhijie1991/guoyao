package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ReceiptManagementEntryInfo extends AbstractReceiptManagementEntryInfo implements Serializable 
{
    public ReceiptManagementEntryInfo()
    {
        super();
    }
    protected ReceiptManagementEntryInfo(String pkField)
    {
        super(pkField);
    }
}