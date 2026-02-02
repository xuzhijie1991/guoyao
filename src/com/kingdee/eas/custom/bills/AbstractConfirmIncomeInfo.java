package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractConfirmIncomeInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractConfirmIncomeInfo()
    {
        this("id");
    }
    protected AbstractConfirmIncomeInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.ConfirmIncomeEntryCollection());
    }
    /**
     * Object: 确认收入 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.ConfirmIncomeEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.ConfirmIncomeEntryCollection)get("entrys");
    }
    /**
     * Object:确认收入's 是否生成凭证property 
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
        return new BOSObjectType("3032C042");
    }
}