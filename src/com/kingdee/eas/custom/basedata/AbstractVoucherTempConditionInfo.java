package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractVoucherTempConditionInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractVoucherTempConditionInfo()
    {
        this("id");
    }
    protected AbstractVoucherTempConditionInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:预制证科目判断条件's 条件对应字段property 
     */
    public String getCorrespondingFileds()
    {
        return getString("correspondingFileds");
    }
    public void setCorrespondingFileds(String item)
    {
        setString("correspondingFileds", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("D5DF9101");
    }
}