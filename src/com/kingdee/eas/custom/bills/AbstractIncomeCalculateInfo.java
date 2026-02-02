package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeCalculateInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeCalculateInfo()
    {
        this("id");
    }
    protected AbstractIncomeCalculateInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection());
    }
    /**
     * Object: 收入分布测算表 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection)get("entrys");
    }
    /**
     * Object:收入分布测算表's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object:收入分布测算表's 类型property 
     */
    public String getType()
    {
        return getString("type");
    }
    public void setType(String item)
    {
        setString("type", item);
    }
    /**
     * Object:收入分布测算表's 是否最新property 
     */
    public boolean isIsLast()
    {
        return getBoolean("isLast");
    }
    public void setIsLast(boolean item)
    {
        setBoolean("isLast", item);
    }
    /**
     * Object:收入分布测算表's 测算类别property 
     */
    public String getTypeName()
    {
        return getString("typeName");
    }
    public void setTypeName(String item)
    {
        setString("typeName", item);
    }
    /**
     * Object:收入分布测算表's 合同版本号property 
     */
    public String getVersion()
    {
        return getString("version");
    }
    public void setVersion(String item)
    {
        setString("version", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("19A9A136");
    }
}