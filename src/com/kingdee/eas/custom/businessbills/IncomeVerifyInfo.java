package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class IncomeVerifyInfo extends AbstractIncomeVerifyInfo implements Serializable 
{
    public IncomeVerifyInfo()
    {
        super();
    }
    protected IncomeVerifyInfo(String pkField)
    {
        super(pkField);
    }
}