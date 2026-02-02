package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAppendTaxEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractAppendTaxEntryInfo()
    {
        this("id");
    }
    protected AbstractAppendTaxEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.basedata.AppendTaxInfo getParent()
    {
        return (com.kingdee.eas.custom.basedata.AppendTaxInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.basedata.AppendTaxInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 税种property 
     */
    public String getTaxes()
    {
        return getString("Taxes");
    }
    public void setTaxes(String item)
    {
        setString("Taxes", item);
    }
    /**
     * Object:分录's 税率property 
     */
    public java.math.BigDecimal getTax()
    {
        return getBigDecimal("tax");
    }
    public void setTax(java.math.BigDecimal item)
    {
        setBigDecimal("tax", item);
    }
    /**
     * Object:分录's 生效日期property 
     */
    public java.util.Date getActDate()
    {
        return getDate("actDate");
    }
    public void setActDate(java.util.Date item)
    {
        setDate("actDate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("579EE029");
    }
}