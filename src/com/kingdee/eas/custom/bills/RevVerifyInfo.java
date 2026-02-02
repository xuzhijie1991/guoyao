package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class RevVerifyInfo extends AbstractRevVerifyInfo implements Serializable 
{
    public RevVerifyInfo()
    {
        super();
    }
    protected RevVerifyInfo(String pkField)
    {
        super(pkField);
    }
}