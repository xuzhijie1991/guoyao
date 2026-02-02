package com.kingdee.eas.custom.commonutil.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractWSIPVisitScheduleInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractWSIPVisitScheduleInfo()
    {
        this("id");
    }
    protected AbstractWSIPVisitScheduleInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:接口IP访问时刻表's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object:接口IP访问时刻表's 接口名称property 
     */
    public String getInterfaceName()
    {
        return getString("interfaceName");
    }
    public void setInterfaceName(String item)
    {
        setString("interfaceName", item);
    }
    /**
     * Object:接口IP访问时刻表's 访问IPproperty 
     */
    public String getClientIP()
    {
        return getString("clientIP");
    }
    public void setClientIP(String item)
    {
        setString("clientIP", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5E49DF28");
    }
}