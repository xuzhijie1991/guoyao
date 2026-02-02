package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class RevVerifyEntryInfo extends AbstractRevVerifyEntryInfo implements Serializable 
{
    public RevVerifyEntryInfo()
    {
        super();
    }
    protected RevVerifyEntryInfo(String pkField)
    {
        super(pkField);
    }
}