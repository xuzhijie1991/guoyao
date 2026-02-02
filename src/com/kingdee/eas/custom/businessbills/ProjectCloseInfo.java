package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class ProjectCloseInfo extends AbstractProjectCloseInfo implements Serializable 
{
    public ProjectCloseInfo()
    {
        super();
    }
    protected ProjectCloseInfo(String pkField)
    {
        super(pkField);
    }
}