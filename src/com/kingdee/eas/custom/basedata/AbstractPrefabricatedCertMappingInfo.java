package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPrefabricatedCertMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractPrefabricatedCertMappingInfo()
    {
        this("id");
    }
    protected AbstractPrefabricatedCertMappingInfo(String pkField)
    {
        super(pkField);
        put("RoleDetials", new com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection());
    }
    /**
     * Object: 预制证关联映射 's 映射明细 property 
     */
    public com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection getRoleDetials()
    {
        return (com.kingdee.eas.custom.basedata.PrefabricatedCertMappingRoleDetialCollection)get("RoleDetials");
    }
    /**
     * Object:预制证关联映射's 模板名称property 
     */
    public String getTemplateName()
    {
        return getString("templateName");
    }
    public void setTemplateName(String item)
    {
        setString("templateName", item);
    }
    /**
     * Object:预制证关联映射's 对应视图property 
     */
    public String getTemplateView()
    {
        return getString("templateView");
    }
    public void setTemplateView(String item)
    {
        setString("templateView", item);
    }
    /**
     * Object:预制证关联映射's 是否使用sql查询property 
     */
    public boolean isIsUseSql()
    {
        return getBoolean("IsUseSql");
    }
    public void setIsUseSql(boolean item)
    {
        setBoolean("IsUseSql", item);
    }
    /**
     * Object:预制证关联映射's 查询sqlproperty 
     */
    public String getSqlCode()
    {
        return getString("sqlCode");
    }
    public void setSqlCode(String item)
    {
        setString("sqlCode", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("8B8FE5F8");
    }
}