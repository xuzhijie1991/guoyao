package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractVoucherTemplateEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractVoucherTemplateEntryInfo()
    {
        this("id");
    }
    protected AbstractVoucherTemplateEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.businessbills.VoucherTemplateInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.VoucherTemplateInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.VoucherTemplateInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 科目编码 property 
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
     * Object:分录's 科目名称property 
     */
    public String getAccountName()
    {
        return getString("accountName");
    }
    public void setAccountName(String item)
    {
        setString("accountName", item);
    }
    /**
     * Object:分录's 借方数据来源property 
     */
    public String getDebitSource()
    {
        return getString("debitSource");
    }
    public void setDebitSource(String item)
    {
        setString("debitSource", item);
    }
    /**
     * Object:分录's 贷方数据来源property 
     */
    public String getCreditSource()
    {
        return getString("creditSource");
    }
    public void setCreditSource(String item)
    {
        setString("creditSource", item);
    }
    /**
     * Object:分录's 事项property 
     */
    public String getEvent()
    {
        return getString("event");
    }
    public void setEvent(String item)
    {
        setString("event", item);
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
     * Object: 分录 's 辅助核算项目1 property 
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
     * Object: 分录 's 辅助核算项目2 property 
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
     * Object:分录's 辅助核算项目1property 
     */
    public String getAsstAccount1Str()
    {
        return getString("asstAccount1Str");
    }
    public void setAsstAccount1Str(String item)
    {
        setString("asstAccount1Str", item);
    }
    /**
     * Object:分录's 系统property 
     */
    public com.kingdee.eas.custom.businessbills.SystemTemEnum getSystem()
    {
        return com.kingdee.eas.custom.businessbills.SystemTemEnum.getEnum(getString("system"));
    }
    public void setSystem(com.kingdee.eas.custom.businessbills.SystemTemEnum item)
    {
		if (item != null) {
        setString("system", item.getValue());
		}
    }
    /**
     * Object:分录's 模块property 
     */
    public com.kingdee.eas.custom.businessbills.ModelTemEnum getModel()
    {
        return com.kingdee.eas.custom.businessbills.ModelTemEnum.getEnum(getString("model"));
    }
    public void setModel(com.kingdee.eas.custom.businessbills.ModelTemEnum item)
    {
		if (item != null) {
        setString("model", item.getValue());
		}
    }
    /**
     * Object:分录's 凭证日期property 
     */
    public com.kingdee.eas.custom.businessbills.VoucherDateTemEnum getVoucherDateEnum()
    {
        return com.kingdee.eas.custom.businessbills.VoucherDateTemEnum.getEnum(getString("voucherDateEnum"));
    }
    public void setVoucherDateEnum(com.kingdee.eas.custom.businessbills.VoucherDateTemEnum item)
    {
		if (item != null) {
        setString("voucherDateEnum", item.getValue());
		}
    }
    /**
     * Object: 分录 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object: 分录 's 费用类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getMoneyType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("moneyType");
    }
    public void setMoneyType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("moneyType", item);
    }
    /**
     * Object: 分录 's 收付对象 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObject()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObject");
    }
    public void setRevObject(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObject", item);
    }
    /**
     * Object:分录's 是否出表property 
     */
    public boolean isIsExport()
    {
        return getBoolean("isExport");
    }
    public void setIsExport(boolean item)
    {
        setBoolean("isExport", item);
    }
    /**
     * Object:分录's 是否起租property 
     */
    public boolean isIsStart()
    {
        return getBoolean("isStart");
    }
    public void setIsStart(boolean item)
    {
        setBoolean("isStart", item);
    }
    /**
     * Object:分录's 是否预收property 
     */
    public boolean isIsPreRev()
    {
        return getBoolean("isPreRev");
    }
    public void setIsPreRev(boolean item)
    {
        setBoolean("isPreRev", item);
    }
    /**
     * Object:分录's 辅助核算项目2property 
     */
    public String getAsstAccount2Str()
    {
        return getString("asstAccount2Str");
    }
    public void setAsstAccount2Str(String item)
    {
        setString("asstAccount2Str", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BFBB5DF1");
    }
}