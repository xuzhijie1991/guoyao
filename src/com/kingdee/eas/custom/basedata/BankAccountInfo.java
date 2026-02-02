package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class BankAccountInfo extends AbstractBankAccountInfo implements Serializable 
{
    public BankAccountInfo()
    {
        super();
    }
    protected BankAccountInfo(String pkField)
    {
        super(pkField);
    }
}