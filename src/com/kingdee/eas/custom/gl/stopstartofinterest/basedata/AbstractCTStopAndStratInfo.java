package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCTStopAndStratInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCTStopAndStratInfo()
    {
        this("id");
    }
    protected AbstractCTStopAndStratInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:合同起息表's 停息月份property 
     */
    public String getStopMonth()
    {
        return getString("stopMonth");
    }
    public void setStopMonth(String item)
    {
        setString("stopMonth", item);
    }
    /**
     * Object:合同起息表's 起息月份property 
     */
    public String getStartMonth()
    {
        return getString("startMonth");
    }
    public void setStartMonth(String item)
    {
        setString("startMonth", item);
    }
    /**
     * Object:合同起息表's 距离本年年底月数差额property 
     */
    public int getLeftYearEnd()
    {
        return getInt("leftYearEnd");
    }
    public void setLeftYearEnd(int item)
    {
        setInt("leftYearEnd", item);
    }
    /**
     * Object:合同起息表's 合同号property 
     */
    public String getCtNum()
    {
        return getString("ctNum");
    }
    public void setCtNum(String item)
    {
        setString("ctNum", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("70697822");
    }
}