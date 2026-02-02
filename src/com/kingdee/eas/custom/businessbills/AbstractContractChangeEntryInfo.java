package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractChangeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractChangeEntryInfo()
    {
        this("id");
    }
    protected AbstractContractChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金序列变更 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.ContractChangeInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ContractChangeInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ContractChangeInfo item)
    {
        put("parent", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("153C2769");
    }
}