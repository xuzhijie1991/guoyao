package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class PreVerifyRedInfo extends AbstractPreVerifyRedInfo implements Serializable 
{
    public PreVerifyRedInfo()
    {
        super();
    }
    protected PreVerifyRedInfo(String pkField)
    {
        super(pkField);
    }
}