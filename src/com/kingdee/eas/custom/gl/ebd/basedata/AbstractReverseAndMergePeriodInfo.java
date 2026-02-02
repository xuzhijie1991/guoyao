package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReverseAndMergePeriodInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractReverseAndMergePeriodInfo()
    {
        this("id");
    }
    protected AbstractReverseAndMergePeriodInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 预提冲销&合并抵消标识期间 's 会计期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("period");
    }
    public void setPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("period", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("310692FC");
    }
}