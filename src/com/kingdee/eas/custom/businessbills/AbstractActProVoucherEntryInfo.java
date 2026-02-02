package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractActProVoucherEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractActProVoucherEntryInfo()
    {
        this("id");
    }
    protected AbstractActProVoucherEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.ActProVoucherInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ActProVoucherInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ActProVoucherInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:分录's 借方property 
     */
    public java.math.BigDecimal getDebit()
    {
        return getBigDecimal("debit");
    }
    public void setDebit(java.math.BigDecimal item)
    {
        setBigDecimal("debit", item);
    }
    /**
     * Object:分录's 贷方property 
     */
    public java.math.BigDecimal getCredit()
    {
        return getBigDecimal("credit");
    }
    public void setCredit(java.math.BigDecimal item)
    {
        setBigDecimal("credit", item);
    }
    /**
     * Object:分录's 摘要property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
    }
    /**
     * Object: 分录 's 辅助核算项组别1 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo getAsstAccount1()
    {
        return (com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo)get("asstAccount1");
    }
    public void setAsstAccount1(com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo item)
    {
        put("asstAccount1", item);
    }
    /**
     * Object: 分录 's 辅助核算项组别2 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo getAsstAccount2()
    {
        return (com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo)get("asstAccount2");
    }
    public void setAsstAccount2(com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo item)
    {
        put("asstAccount2", item);
    }
    /**
     * Object:分录's 辅助核算项明细名称1property 
     */
    public String getAsstActTypeName1()
    {
        return getString("asstActTypeName1");
    }
    public void setAsstActTypeName1(String item)
    {
        setString("asstActTypeName1", item);
    }
    /**
     * Object:分录's 辅助核算项明细名称2property 
     */
    public String getAsstActTypeName2()
    {
        return getString("asstActTypeName2");
    }
    public void setAsstActTypeName2(String item)
    {
        setString("asstActTypeName2", item);
    }
    /**
     * Object: 分录 's 现金流 property 
     */
    public com.kingdee.eas.basedata.assistant.CashFlowItemInfo getCashFlowItem()
    {
        return (com.kingdee.eas.basedata.assistant.CashFlowItemInfo)get("cashFlowItem");
    }
    public void setCashFlowItem(com.kingdee.eas.basedata.assistant.CashFlowItemInfo item)
    {
        put("cashFlowItem", item);
    }
    /**
     * Object:分录's 辅助核算项明细ID2property 
     */
    public String getAsstActTypeID2()
    {
        return getString("asstActTypeID2");
    }
    public void setAsstActTypeID2(String item)
    {
        setString("asstActTypeID2", item);
    }
    /**
     * Object:分录's 辅助核算项明细ID1property 
     */
    public String getAsstActTypeID1()
    {
        return getString("asstActTypeID1");
    }
    public void setAsstActTypeID1(String item)
    {
        setString("asstActTypeID1", item);
    }
    /**
     * Object: 分录 's 科目 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getAccount()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("account");
    }
    public void setAccount(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("account", item);
    }
    /**
     * Object:分录's 科目编码property 
     */
    public String getAccountNumber()
    {
        return getString("accountNumber");
    }
    public void setAccountNumber(String item)
    {
        setString("accountNumber", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E175F266");
    }
}