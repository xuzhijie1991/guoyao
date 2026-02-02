package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractChangeAssEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractContractChangeAssEntryInfo()
    {
        this("id");
    }
    protected AbstractContractChangeAssEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 资金计划变更 's null property 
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
        return new BOSObjectType("87F6701A");
    }
}