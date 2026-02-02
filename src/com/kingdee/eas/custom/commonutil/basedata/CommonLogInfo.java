package com.kingdee.eas.custom.commonutil.basedata;

import java.io.Serializable;

public class CommonLogInfo extends AbstractCommonLogInfo implements Serializable 
{
    public CommonLogInfo()
    {
        super();
    }
    protected CommonLogInfo(String pkField)
    {
        super(pkField);
    }
}