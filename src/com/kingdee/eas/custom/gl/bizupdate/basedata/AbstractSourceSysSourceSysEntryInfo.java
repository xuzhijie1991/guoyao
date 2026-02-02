package com.kingdee.eas.custom.gl.bizupdate.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractSourceSysSourceSysEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractSourceSysSourceSysEntryInfo()
    {
        this("id");
    }
    protected AbstractSourceSysSourceSysEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 用户配置 's null property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 用户配置 's 执行用户 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getOwner()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("owner");
    }
    public void setOwner(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("owner", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("CE80B015");
    }
}