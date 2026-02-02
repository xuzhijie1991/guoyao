package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class DebitAccountMappingInfo extends AbstractDebitAccountMappingInfo implements Serializable 
{
    public DebitAccountMappingInfo()
    {
        super();
    }
    protected DebitAccountMappingInfo(String pkField)
    {
        super(pkField);
    }
}