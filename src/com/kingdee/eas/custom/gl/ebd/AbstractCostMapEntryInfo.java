package com.kingdee.eas.custom.gl.ebd;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostMapEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractCostMapEntryInfo()
    {
        this("id");
    }
    protected AbstractCostMapEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.gl.ebd.CostMapInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.ebd.CostMapInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.ebd.CostMapInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 对应预算系统字段property 
     */
    public String getBudgeting()
    {
        return getString("budgeting");
    }
    public void setBudgeting(String item)
    {
        setString("budgeting", item);
    }
    /**
     * Object: 分录 's 辅助核算项类别 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo getAsstActTypeGroup()
    {
        return (com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo)get("asstActTypeGroup");
    }
    public void setAsstActTypeGroup(com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeGroupInfo item)
    {
        put("asstActTypeGroup", item);
    }
    /**
     * Object: 分录 's null property 
     */
    public com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo getAssistActItem()
    {
        return (com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo)get("assistActItem");
    }
    public void setAssistActItem(com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo item)
    {
        put("assistActItem", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("CEC5E048");
    }
}