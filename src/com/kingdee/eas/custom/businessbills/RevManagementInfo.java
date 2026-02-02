package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class RevManagementInfo extends AbstractRevManagementInfo implements Serializable 
{
    public RevManagementInfo()
    {
        super();
    }
    protected RevManagementInfo(String pkField)
    {
        super(pkField);
    }
}