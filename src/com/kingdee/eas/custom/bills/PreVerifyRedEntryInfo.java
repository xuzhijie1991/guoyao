package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PreVerifyRedEntryInfo extends AbstractPreVerifyRedEntryInfo implements Serializable 
{
    public PreVerifyRedEntryInfo()
    {
        super();
    }
    protected PreVerifyRedEntryInfo(String pkField)
    {
        super(pkField);
    }
}