package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class CostShareInfo extends AbstractCostShareInfo implements Serializable 
{
    public CostShareInfo()
    {
        super();
    }
    protected CostShareInfo(String pkField)
    {
        super(pkField);
    }
}