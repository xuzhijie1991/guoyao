package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractExpenseTypeAccountMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractExpenseTypeAccountMappingInfo()
    {
        this("id");
    }
    protected AbstractExpenseTypeAccountMappingInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingEntryCollection());
        put("BillTypeEntry", new com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingBillTypeEntryCollection());
    }
    /**
     * Object: 费用类型科目对照表 's 费用明细映射 property 
     */
    public com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingEntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingEntryCollection)get("Entry");
    }
    /**
     * Object: 费用类型科目对照表 's 单据类型 property 
     */
    public com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingBillTypeEntryCollection getBillTypeEntry()
    {
        return (com.kingdee.eas.custom.gl.ebd.basedata.ExpenseTypeAccountMappingBillTypeEntryCollection)get("BillTypeEntry");
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("DACF33EB");
    }
}