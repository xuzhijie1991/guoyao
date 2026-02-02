package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class DepartmentInfo extends AbstractDepartmentInfo implements Serializable 
{
    public DepartmentInfo()
    {
        super();
    }
    protected DepartmentInfo(String pkField)
    {
        super(pkField);
    }
}