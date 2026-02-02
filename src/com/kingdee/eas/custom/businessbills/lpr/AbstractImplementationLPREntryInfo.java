package com.kingdee.eas.custom.businessbills.lpr;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractImplementationLPREntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractImplementationLPREntryInfo()
    {
        this("id");
    }
    protected AbstractImplementationLPREntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.lpr.ImplementationLPRInfo item)
    {
        put("parent", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("A063851D");
    }
}