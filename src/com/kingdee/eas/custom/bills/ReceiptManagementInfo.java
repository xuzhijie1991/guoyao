package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class ReceiptManagementInfo extends AbstractReceiptManagementInfo implements Serializable 
{
    public ReceiptManagementInfo()
    {
        super();
    }
    protected ReceiptManagementInfo(String pkField)
    {
        super(pkField);
    }
}