package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;

public class SingleBankChangeInfo extends AbstractSingleBankChangeInfo implements Serializable 
{
    public SingleBankChangeInfo()
    {
        super();
    }
    protected SingleBankChangeInfo(String pkField)
    {
        super(pkField);
    }
}