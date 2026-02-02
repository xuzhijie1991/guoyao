package com.kingdee.eas.custom;

import java.io.Serializable;

public class CusParamInfo extends AbstractCusParamInfo implements Serializable 
{
    public CusParamInfo()
    {
        super();
    }
    protected CusParamInfo(String pkField)
    {
        super(pkField);
    }
}