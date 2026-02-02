package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractActProTemplateMappingCompanyInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractActProTemplateMappingCompanyInfo()
    {
        this("id");
    }
    protected AbstractActProTemplateMappingCompanyInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyEntryCollection());
    }
    /**
     * Object: 预制证模板映射公司 's 公司 property 
     */
    public com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyEntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.ActProTemplateMappingCompanyEntryCollection)get("Entry");
    }
    /**
     * Object: 预制证模板映射公司 's 预制证模板 property 
     */
    public com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo getTemplate()
    {
        return (com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo)get("template");
    }
    public void setTemplate(com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo item)
    {
        put("template", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0E04D38A");
    }
}