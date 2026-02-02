package com.kingdee.eas.custom.gl.oaextends.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInvoiceTypeOAConfigInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInvoiceTypeOAConfigInfo()
    {
        this("id");
    }
    protected AbstractInvoiceTypeOAConfigInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:发票类型OA配置表's 禁用property 
     */
    public boolean isDisable()
    {
        return getBoolean("disable");
    }
    public void setDisable(boolean item)
    {
        setBoolean("disable", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("71E8D893");
    }
}