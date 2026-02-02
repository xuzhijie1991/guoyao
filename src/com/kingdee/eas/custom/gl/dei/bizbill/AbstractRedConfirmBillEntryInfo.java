package com.kingdee.eas.custom.gl.dei.bizbill;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRedConfirmBillEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractRedConfirmBillEntryInfo()
    {
        this("id");
    }
    protected AbstractRedConfirmBillEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillInfo item)
    {
        put("parent", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("D9FBC244");
    }
}