package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class PayFundInfo extends AbstractPayFundInfo implements Serializable 
{
    public PayFundInfo()
    {
        super();
    }
    protected PayFundInfo(String pkField)
    {
        super(pkField);
    }
}