package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class InterfaceLogEntryInfo extends AbstractInterfaceLogEntryInfo implements Serializable 
{
    public InterfaceLogEntryInfo()
    {
        super();
    }
    protected InterfaceLogEntryInfo(String pkField)
    {
        super(pkField);
    }
}