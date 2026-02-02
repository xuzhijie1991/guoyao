package com.kingdee.eas.custom.gl.bizupdate.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractSourceSysInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractSourceSysInfo()
    {
        this("id");
    }
    protected AbstractSourceSysInfo(String pkField)
    {
        super(pkField);
        put("SourceSysEntry", new com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysSourceSysEntryCollection());
    }
    /**
     * Object:来源系统's 是否异步响应property 
     */
    public boolean isIsAsyn()
    {
        return getBoolean("isAsyn");
    }
    public void setIsAsyn(boolean item)
    {
        setBoolean("isAsyn", item);
    }
    /**
     * Object:来源系统's 是否禁用property 
     */
    public boolean isDisable()
    {
        return getBoolean("disable");
    }
    public void setDisable(boolean item)
    {
        setBoolean("disable", item);
    }
    /**
     * Object: 来源系统 's 用户配置 property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysSourceSysEntryCollection getSourceSysEntry()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysSourceSysEntryCollection)get("SourceSysEntry");
    }
    /**
     * Object:来源系统's 回调地址property 
     */
    public String getCallbackURL()
    {
        return getString("callbackURL");
    }
    public void setCallbackURL(String item)
    {
        setString("callbackURL", item);
    }
    /**
     * Object:来源系统's 发票回传地址property 
     */
    public String getInvoiceCallBackUrl()
    {
        return getString("invoiceCallBackUrl");
    }
    public void setInvoiceCallBackUrl(String item)
    {
        setString("invoiceCallBackUrl", item);
    }
    /**
     * Object:来源系统's 是否中转property 
     */
    public boolean isTransfer()
    {
        return getBoolean("transfer");
    }
    public void setTransfer(boolean item)
    {
        setBoolean("transfer", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("317529D5");
    }
}