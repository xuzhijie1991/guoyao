package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractExpenseTypeAccountMappingEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractExpenseTypeAccountMappingEntryInfo()
    {
        this("id");
    }
    protected AbstractExpenseTypeAccountMappingEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 费用明细映射 's null property 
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
     * Object: 费用明细映射 's 费用类型编码 property 
     */
    public com.kingdee.eas.cp.bc.ExpenseTypeInfo getExpenseType()
    {
        return (com.kingdee.eas.cp.bc.ExpenseTypeInfo)get("expenseType");
    }
    public void setExpenseType(com.kingdee.eas.cp.bc.ExpenseTypeInfo item)
    {
        put("expenseType", item);
    }
    /**
     * Object: 费用明细映射 's 科目编码 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getAccountView()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("accountView");
    }
    public void setAccountView(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("accountView", item);
    }
    /**
     * Object: 费用明细映射 's 辅助核算项 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo getAsstType()
    {
        return (com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo)get("asstType");
    }
    public void setAsstType(com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo item)
    {
        put("asstType", item);
    }
    /**
     * Object:费用明细映射's 核算项IDproperty 
     */
    public String getAsstActItemID()
    {
        return getString("asstActItemID");
    }
    public void setAsstActItemID(String item)
    {
        setString("asstActItemID", item);
    }
    /**
     * Object:费用明细映射's 核算项编码property 
     */
    public String getAsstActItemNumber()
    {
        return getString("asstActItemNumber");
    }
    public void setAsstActItemNumber(String item)
    {
        setString("asstActItemNumber", item);
    }
    /**
     * Object:费用明细映射's 核算项名称property 
     */
    public String getAsstActItemName()
    {
        return getString("asstActItemName");
    }
    public void setAsstActItemName(String item)
    {
        setString("asstActItemName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2ABB9F47");
    }
}