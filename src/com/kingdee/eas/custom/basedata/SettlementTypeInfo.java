package com.kingdee.eas.custom.basedata;

import java.io.Serializable;

public class SettlementTypeInfo extends AbstractSettlementTypeInfo implements Serializable 
{
    public SettlementTypeInfo()
    {
        super();
    }
    protected SettlementTypeInfo(String pkField)
    {
        super(pkField);
    }
}