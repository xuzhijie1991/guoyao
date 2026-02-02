package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;

public class CustomerNameChangeEntryInfo extends AbstractCustomerNameChangeEntryInfo implements Serializable 
{
    public CustomerNameChangeEntryInfo()
    {
        super();
    }
    protected CustomerNameChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
}