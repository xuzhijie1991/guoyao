package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class MoneyTypeInfo extends AbstractMoneyTypeInfo implements Serializable 
{
    public MoneyTypeInfo()
    {
        super();
    }
    protected MoneyTypeInfo(String pkField)
    {
        super(pkField);
    }
}