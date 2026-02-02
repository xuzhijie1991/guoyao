package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPayFundInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractPayFundInfo()
    {
        this("id");
    }
    protected AbstractPayFundInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 付款类型 's 金蝶结算方式 property 
     */
    public com.kingdee.eas.custom.basedata.SettlementTypeInfo getSettlementType()
    {
        return (com.kingdee.eas.custom.basedata.SettlementTypeInfo)get("SettlementType");
    }
    public void setSettlementType(com.kingdee.eas.custom.basedata.SettlementTypeInfo item)
    {
        put("SettlementType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("99003D25");
    }
}