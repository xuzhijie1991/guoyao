package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizInterfaceConfigEntry4UserFilterInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractBizInterfaceConfigEntry4UserFilterInfo()
    {
        this("id");
    }
    protected AbstractBizInterfaceConfigEntry4UserFilterInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 可访问用户 's null property 
     */
    public com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo getParent()
    {
        return (com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bizinterface.BizInterfaceConfigInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:可访问用户's 用户名property 
     */
    public String getUserName()
    {
        return getString("userName");
    }
    public void setUserName(String item)
    {
        setString("userName", item);
    }
    /**
     * Object:可访问用户's 权限级别property 
     */
    public com.kingdee.eas.custom.businessbills.RoleLevelEnum getRoleLevel()
    {
        return com.kingdee.eas.custom.businessbills.RoleLevelEnum.getEnum(getString("roleLevel"));
    }
    public void setRoleLevel(com.kingdee.eas.custom.businessbills.RoleLevelEnum item)
    {
		if (item != null) {
        setString("roleLevel", item.getValue());
		}
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("3ABBC8AA");
    }
}