package com.kingdee.eas.custom.gl.customer;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCustomerNameChangeInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractCustomerNameChangeInfo()
    {
        this("id");
    }
    protected AbstractCustomerNameChangeInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.gl.customer.CustomerNameChangeEntryCollection());
    }
    /**
     * Object: 客户名称变更单 's 分录 property 
     */
    public com.kingdee.eas.custom.gl.customer.CustomerNameChangeEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.gl.customer.CustomerNameChangeEntryCollection)get("entrys");
    }
    /**
     * Object:客户名称变更单's 变更时间property 
     */
    public java.util.Date getChangeDate()
    {
        return getDate("changeDate");
    }
    public void setChangeDate(java.util.Date item)
    {
        setDate("changeDate", item);
    }
    /**
     * Object:客户名称变更单's 客户名称（变更前）property 
     */
    public String getOldName()
    {
        return getString("oldName");
    }
    public void setOldName(String item)
    {
        setString("oldName", item);
    }
    /**
     * Object:客户名称变更单's 客户名称（变更后）property 
     */
    public String getNewName()
    {
        return getString("newName");
    }
    public void setNewName(String item)
    {
        setString("newName", item);
    }
    /**
     * Object:客户名称变更单's 是否开票信息变更property 
     */
    public com.kingdee.eas.custom.gl.customer.BooleanEnum getInvoice()
    {
        return com.kingdee.eas.custom.gl.customer.BooleanEnum.getEnum(getString("invoice"));
    }
    public void setInvoice(com.kingdee.eas.custom.gl.customer.BooleanEnum item)
    {
		if (item != null) {
        setString("invoice", item.getValue());
		}
    }
    /**
     * Object:客户名称变更单's 发票类型（变更后）property 
     */
    public com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum getInvType()
    {
        return com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum.getEnum(getInt("invType"));
    }
    public void setInvType(com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum item)
    {
		if (item != null) {
        setInt("invType", item.getValue());
		}
    }
    /**
     * Object:客户名称变更单's 纳税人类别（变更后）property 
     */
    public com.kingdee.eas.tm.im.TaxpayerTypeEnum getTaxerTyper()
    {
        return com.kingdee.eas.tm.im.TaxpayerTypeEnum.getEnum(getInt("taxerTyper"));
    }
    public void setTaxerTyper(com.kingdee.eas.tm.im.TaxpayerTypeEnum item)
    {
		if (item != null) {
        setInt("taxerTyper", item.getValue());
		}
    }
    /**
     * Object:客户名称变更单's 纳税人识别号（变更后）property 
     */
    public String getTaxCoding()
    {
        return getString("taxCoding");
    }
    public void setTaxCoding(String item)
    {
        setString("taxCoding", item);
    }
    /**
     * Object:客户名称变更单's 开票电话（变更后）property 
     */
    public String getTelephone()
    {
        return getString("telephone");
    }
    public void setTelephone(String item)
    {
        setString("telephone", item);
    }
    /**
     * Object:客户名称变更单's 开户账号（变更后）property 
     */
    public String getCardBank()
    {
        return getString("cardBank");
    }
    public void setCardBank(String item)
    {
        setString("cardBank", item);
    }
    /**
     * Object:客户名称变更单's 开户银行（变更后）property 
     */
    public String getOpenBank()
    {
        return getString("openBank");
    }
    public void setOpenBank(String item)
    {
        setString("openBank", item);
    }
    /**
     * Object:客户名称变更单's 开票地址（变更后）property 
     */
    public String getAddress()
    {
        return getString("address");
    }
    public void setAddress(String item)
    {
        setString("address", item);
    }
    /**
     * Object:客户名称变更单's 变更状态property 
     */
    public com.kingdee.eas.custom.gl.customer.StateEnum getState()
    {
        return com.kingdee.eas.custom.gl.customer.StateEnum.getEnum(getString("state"));
    }
    public void setState(com.kingdee.eas.custom.gl.customer.StateEnum item)
    {
		if (item != null) {
        setString("state", item.getValue());
		}
    }
    /**
     * Object:客户名称变更单's 变更结果说明property 
     */
    public String getExplain()
    {
        return getString("explain");
    }
    public void setExplain(String item)
    {
        setString("explain", item);
    }
    /**
     * Object:客户名称变更单's 客户编号property 
     */
    public String getCustomerNumber()
    {
        return getString("customerNumber");
    }
    public void setCustomerNumber(String item)
    {
        setString("customerNumber", item);
    }
    /**
     * Object: 客户名称变更单 's 客户 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getCustomer()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("customer");
    }
    public void setCustomer(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("customer", item);
    }
    /**
     * Object: 客户名称变更单 's 供应商 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getSupplier()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("supplier");
    }
    public void setSupplier(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("supplier", item);
    }
    /**
     * Object:客户名称变更单's 是否电子发票（变更后）property 
     */
    public boolean isIsElectronicInvoice()
    {
        return getBoolean("isElectronicInvoice");
    }
    public void setIsElectronicInvoice(boolean item)
    {
        setBoolean("isElectronicInvoice", item);
    }
    /**
     * Object:客户名称变更单's 用户创建property 
     */
    public boolean isUserCreate()
    {
        return getBoolean("userCreate");
    }
    public void setUserCreate(boolean item)
    {
        setBoolean("userCreate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("B663C6A5");
    }
}