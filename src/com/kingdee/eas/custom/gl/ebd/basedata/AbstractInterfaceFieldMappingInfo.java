package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterfaceFieldMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInterfaceFieldMappingInfo()
    {
        this("id");
    }
    protected AbstractInterfaceFieldMappingInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:费用细分所在地映射维护's 辅助核算项类别property 
     */
    public String getItemName()
    {
        return getString("itemName");
    }
    public void setItemName(String item)
    {
        setString("itemName", item);
    }
    /**
     * Object: 费用细分所在地映射维护 's 辅助核算项 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo getAsstActType()
    {
        return (com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo)get("asstActType");
    }
    public void setAsstActType(com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo item)
    {
        put("asstActType", item);
    }
    /**
     * Object:费用细分所在地映射维护's 对应预算系统字段名property 
     */
    public String getItemField()
    {
        return getString("itemField");
    }
    public void setItemField(String item)
    {
        setString("itemField", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E3005005");
    }
}