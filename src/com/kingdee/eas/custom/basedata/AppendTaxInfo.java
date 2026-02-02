package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class AppendTaxInfo extends AbstractAppendTaxInfo implements Serializable 
{
    public AppendTaxInfo()
    {
        super();
    }
    protected AppendTaxInfo(String pkField)
    {
        super(pkField);
    }
}