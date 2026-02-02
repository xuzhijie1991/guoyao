package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;

public class InterfaceFieldMappingInfo extends AbstractInterfaceFieldMappingInfo implements Serializable 
{
    public InterfaceFieldMappingInfo()
    {
        super();
    }
    protected InterfaceFieldMappingInfo(String pkField)
    {
        super(pkField);
    }
}