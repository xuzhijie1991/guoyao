package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;

public class BizInterfaceConfigInfo extends AbstractBizInterfaceConfigInfo implements Serializable 
{
    public BizInterfaceConfigInfo()
    {
        super();
    }
    protected BizInterfaceConfigInfo(String pkField)
    {
        super(pkField);
    }
}