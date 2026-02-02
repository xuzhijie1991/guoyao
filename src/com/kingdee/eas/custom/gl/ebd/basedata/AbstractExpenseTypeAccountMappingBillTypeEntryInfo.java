package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractExpenseTypeAccountMappingBillTypeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractExpenseTypeAccountMappingBillTypeEntryInfo()
    {
        this("id");
    }
    protected AbstractExpenseTypeAccountMappingBillTypeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 单据类型 's null property 
     */
    public com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo getParent()
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:单据类型's 单据类型名称property 
     */
    public String getBillType()
    {
        return getString("billType");
    }
    public void setBillType(String item)
    {
        setString("billType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0D6582E6");
    }
}