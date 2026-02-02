package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDepartmentInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractDepartmentInfo()
    {
        this("id");
    }
    protected AbstractDepartmentInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 部门维护 's 业务部 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getDept()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("dept");
    }
    public void setDept(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("dept", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("A90532BA");
    }
}