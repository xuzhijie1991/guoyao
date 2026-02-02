package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractActProTemplateMappingCompanyEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractActProTemplateMappingCompanyEntryInfo()
    {
        this("id");
    }
    protected AbstractActProTemplateMappingCompanyEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 公司 's null property 
     */
    public com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 公司 's 公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object:公司's 禁用property 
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
        return new BOSObjectType("1283EB08");
    }
}