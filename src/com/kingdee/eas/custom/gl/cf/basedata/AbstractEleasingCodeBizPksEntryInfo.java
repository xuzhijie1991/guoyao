package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractEleasingCodeBizPksEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractEleasingCodeBizPksEntryInfo()
    {
        this("id");
    }
    protected AbstractEleasingCodeBizPksEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 业务单据IDproperty 
     */
    public String getBizPk()
    {
        return getString("bizPk");
    }
    public void setBizPk(String item)
    {
        setString("bizPk", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("836382C8");
    }
}