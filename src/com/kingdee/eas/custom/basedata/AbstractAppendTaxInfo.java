package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAppendTaxInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractAppendTaxInfo()
    {
        this("id");
    }
    protected AbstractAppendTaxInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.basedata.AppendTaxEntryCollection());
    }
    /**
     * Object: 附加税率 's 分录 property 
     */
    public com.kingdee.eas.custom.basedata.AppendTaxEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.basedata.AppendTaxEntryCollection)get("entrys");
    }
    /**
     * Object: 附加税率 's 公司 property 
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
        return new BOSObjectType("187B6DC9");
    }
}