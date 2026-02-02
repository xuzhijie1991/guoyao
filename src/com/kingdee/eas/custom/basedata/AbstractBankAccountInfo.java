package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBankAccountInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractBankAccountInfo()
    {
        this("id");
    }
    protected AbstractBankAccountInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:银行科目's 本方账户property 
     */
    public String getEleAccount()
    {
        return getString("eleAccount");
    }
    public void setEleAccount(String item)
    {
        setString("eleAccount", item);
    }
    /**
     * Object:银行科目's 本方账户property 
     */
    public String getEleNumber()
    {
        return getString("eleNumber");
    }
    public void setEleNumber(String item)
    {
        setString("eleNumber", item);
    }
    /**
     * Object: 银行科目 's 开户行 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getEasBankAccount()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("easBankAccount");
    }
    public void setEasBankAccount(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("easBankAccount", item);
    }
    /**
     * Object: 银行科目 's 银行账户 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo getEasBankNumber()
    {
        return (com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo)get("easBankNumber");
    }
    public void setEasBankNumber(com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo item)
    {
        put("easBankNumber", item);
    }
    /**
     * Object:银行科目's 银行简称及后四位property 
     */
    public String getBankSimpleName()
    {
        return getString("bankSimpleName");
    }
    public void setBankSimpleName(String item)
    {
        setString("bankSimpleName", item);
    }
    /**
     * Object:银行科目's 金融机构property 
     */
    public String getBanktxt()
    {
        return getString("Banktxt");
    }
    public void setBanktxt(String item)
    {
        setString("Banktxt", item);
    }
    /**
     * Object: 银行科目 's 公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object: 银行科目 's 科目 property 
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
     * Object: 银行科目 's 辅助核算项 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBank()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bank");
    }
    public void setBank(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bank", item);
    }
    /**
     * Object: 银行科目 's 二级科目 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getSettlement()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("settlement");
    }
    public void setSettlement(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("settlement", item);
    }
    /**
     * Object: 银行科目 's null property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccountBank()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("accountBank");
    }
    public void setAccountBank(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("accountBank", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2558DDE9");
    }
}