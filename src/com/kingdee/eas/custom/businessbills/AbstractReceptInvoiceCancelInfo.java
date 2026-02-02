package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReceptInvoiceCancelInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractReceptInvoiceCancelInfo()
    {
        this("id");
    }
    protected AbstractReceptInvoiceCancelInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:票据作废's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("4EB46F27");
    }
}