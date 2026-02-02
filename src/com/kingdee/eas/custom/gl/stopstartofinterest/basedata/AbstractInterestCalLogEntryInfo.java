package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterestCalLogEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractInterestCalLogEntryInfo()
    {
        this("id");
    }
    protected AbstractInterestCalLogEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 第1个表体 's null property 
     */
    public com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.stopstartofinterest.basedata.InterestCalLogInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:第1个表体's 合同号property 
     */
    public String getCtNum()
    {
        return getString("ctNum");
    }
    public void setCtNum(String item)
    {
        setString("ctNum", item);
    }
    /**
     * Object:第1个表体's 是否成功property 
     */
    public boolean isSuccess()
    {
        return getBoolean("success");
    }
    public void setSuccess(boolean item)
    {
        setBoolean("success", item);
    }
    /**
     * Object:第1个表体's 备注property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("6C1C40B0");
    }
}