package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractSettlementTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractSettlementTypeInfo()
    {
        this("id");
    }
    protected AbstractSettlementTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 结算方式 's 金蝶结算方式 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getPayfund()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("payfund");
    }
    public void setPayfund(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("payfund", item);
    }
    /**
     * Object:结算方式's 编码property 
     */
    public String getEasNumber()
    {
        return getString("easNumber");
    }
    public void setEasNumber(String item)
    {
        setString("easNumber", item);
    }
    /**
     * Object:结算方式's 名称property 
     */
    public String getEasName()
    {
        return getString("easName");
    }
    public void setEasName(String item)
    {
        setString("easName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("6784CB6B");
    }
}