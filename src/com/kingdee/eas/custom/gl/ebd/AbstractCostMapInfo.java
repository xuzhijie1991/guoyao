package com.kingdee.eas.custom.gl.ebd;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostMapInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractCostMapInfo()
    {
        this("id");
    }
    protected AbstractCostMapInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.gl.ebd.CostMapEntryCollection());
    }
    /**
     * Object: 费用细分所在地映射维护 's 分录 property 
     */
    public com.kingdee.eas.custom.gl.ebd.CostMapEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.gl.ebd.CostMapEntryCollection)get("entrys");
    }
    /**
     * Object: 费用细分所在地映射维护 's 公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F72E964A");
    }
}