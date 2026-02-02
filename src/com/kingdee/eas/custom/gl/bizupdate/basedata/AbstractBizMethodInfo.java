package com.kingdee.eas.custom.gl.bizupdate.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizMethodInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractBizMethodInfo()
    {
        this("id");
    }
    protected AbstractBizMethodInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:业务方法's 值property 
     */
    public int getVal()
    {
        return getInt("val");
    }
    public void setVal(int item)
    {
        setInt("val", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("B321E4F7");
    }
}