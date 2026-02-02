package com.kingdee.eas.custom.demo;

import java.io.Serializable;

public class InterfaceDetailsInfo extends AbstractInterfaceDetailsInfo implements Serializable 
{
    public InterfaceDetailsInfo()
    {
        super();
    }
    protected InterfaceDetailsInfo(String pkField)
    {
        super(pkField);
    }
}