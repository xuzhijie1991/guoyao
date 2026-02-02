package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCustomerNameChangeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractCustomerNameChangeEntryInfo()
    {
        this("id");
    }
    protected AbstractCustomerNameChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.customer.CustomerNameChangeInfo item)
    {
        put("parent", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("CC97B0CD");
    }
}