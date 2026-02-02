package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class AppendTaxEntryInfo extends AbstractAppendTaxEntryInfo implements Serializable 
{
    public AppendTaxEntryInfo()
    {
        super();
    }
    protected AppendTaxEntryInfo(String pkField)
    {
        super(pkField);
    }
}