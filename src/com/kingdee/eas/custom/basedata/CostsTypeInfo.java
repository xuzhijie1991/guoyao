package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class CostsTypeInfo extends AbstractCostsTypeInfo implements Serializable 
{
    public CostsTypeInfo()
    {
        super();
    }
    protected CostsTypeInfo(String pkField)
    {
        super(pkField);
    }
}