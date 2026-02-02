package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class InterfaceLogInfo extends AbstractInterfaceLogInfo implements Serializable 
{
    public InterfaceLogInfo()
    {
        super();
    }
    protected InterfaceLogInfo(String pkField)
    {
        super(pkField);
    }
}