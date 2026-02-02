package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PreVerifyEntryInfo extends AbstractPreVerifyEntryInfo implements Serializable 
{
    public PreVerifyEntryInfo()
    {
        super();
    }
    protected PreVerifyEntryInfo(String pkField)
    {
        super(pkField);
    }
}