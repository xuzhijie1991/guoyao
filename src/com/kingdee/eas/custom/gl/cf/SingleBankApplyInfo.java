package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class SingleBankApplyInfo extends AbstractSingleBankApplyInfo implements Serializable 
{
    public SingleBankApplyInfo()
    {
        super();
    }
    protected SingleBankApplyInfo(String pkField)
    {
        super(pkField);
    }
}