package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PreVerifyInfo extends AbstractPreVerifyInfo implements Serializable 
{
    public PreVerifyInfo()
    {
        super();
    }
    protected PreVerifyInfo(String pkField)
    {
        super(pkField);
    }
}