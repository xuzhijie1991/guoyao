package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;

public class CustomerLogInfo extends AbstractCustomerLogInfo implements Serializable 
{
    public CustomerLogInfo()
    {
        super();
    }
    protected CustomerLogInfo(String pkField)
    {
        super(pkField);
    }
}