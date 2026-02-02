package com.kingdee.eas.custom.gl.dei.bizbill;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRedConfirmBillInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRedConfirmBillInfo()
    {
        this("id");
    }
    protected AbstractRedConfirmBillInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillEntryCollection());
    }
    /**
     * Object: 红字确认单 's 分录 property 
     */
    public com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.gl.dei.bizbill.RedConfirmBillEntryCollection)get("entrys");
    }
    /**
     * Object:红字确认单's 是否生成凭证property 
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
        return new BOSObjectType("981A66CE");
    }
}