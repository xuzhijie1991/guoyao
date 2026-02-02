package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReceiptPrintingBillInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractReceiptPrintingBillInfo()
    {
        this("id");
    }
    protected AbstractReceiptPrintingBillInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收据打印单's 是否生成凭证property 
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
     * Object: 收据打印单 's 合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNumber");
    }
    public void setContractNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNumber", item);
    }
    /**
     * Object: 收据打印单 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getLessee()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("lessee");
    }
    public void setLessee(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("lessee", item);
    }
    /**
     * Object:收据打印单's 应收日期property 
     */
    public java.util.Date getReceiptDate()
    {
        return getDate("receiptDate");
    }
    public void setReceiptDate(java.util.Date item)
    {
        setDate("receiptDate", item);
    }
    /**
     * Object:收据打印单's 收款金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    /**
     * Object: 收据打印单 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costType");
    }
    public void setCostType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costType", item);
    }
    /**
     * Object:收据打印单's 期次property 
     */
    public int getPeriodNumber()
    {
        return getInt("periodNumber");
    }
    public void setPeriodNumber(int item)
    {
        setInt("periodNumber", item);
    }
    /**
     * Object: 收据打印单 's 公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompanyID()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("companyID");
    }
    public void setCompanyID(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("companyID", item);
    }
    /**
     * Object:收据打印单's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    /**
     * Object:收据打印单's 备注property 
     */
    public String getInvoiceDescripiton()
    {
        return getString("InvoiceDescripiton");
    }
    public void setInvoiceDescripiton(String item)
    {
        setString("InvoiceDescripiton", item);
    }
    /**
     * Object:收据打印单's 结算方式property 
     */
    public String getPayType()
    {
        return getString("payType");
    }
    public void setPayType(String item)
    {
        setString("payType", item);
    }
    /**
     * Object:收据打印单's 是否打印property 
     */
    public boolean isIsPrint()
    {
        return getBoolean("isPrint");
    }
    public void setIsPrint(boolean item)
    {
        setBoolean("isPrint", item);
    }
    /**
     * Object:收据打印单's 打印次数property 
     */
    public int getPrintNumber()
    {
        return getInt("printNumber");
    }
    public void setPrintNumber(int item)
    {
        setInt("printNumber", item);
    }
    /**
     * Object:收据打印单's 是否作废property 
     */
    public boolean isIsCancle()
    {
        return getBoolean("isCancle");
    }
    public void setIsCancle(boolean item)
    {
        setBoolean("isCancle", item);
    }
    /**
     * Object:收据打印单's 资金计划IDproperty 
     */
    public String getPlanId()
    {
        return getString("planId");
    }
    public void setPlanId(String item)
    {
        setString("planId", item);
    }
    /**
     * Object:收据打印单's 承租人（新）property 
     */
    public String getTenantStr()
    {
        return getString("tenantStr");
    }
    public void setTenantStr(String item)
    {
        setString("tenantStr", item);
    }
    /**
     * Object:收据打印单's 下载地址property 
     */
    public String getDownUrl()
    {
        return getString("downUrl");
    }
    public void setDownUrl(String item)
    {
        setString("downUrl", item);
    }
    /**
     * Object:收据打印单's 收据类型property 
     */
    public com.kingdee.eas.custom.businessbills.ReceiptTypeEnum getReceiptType()
    {
        return com.kingdee.eas.custom.businessbills.ReceiptTypeEnum.getEnum(getString("receiptType"));
    }
    public void setReceiptType(com.kingdee.eas.custom.businessbills.ReceiptTypeEnum item)
    {
		if (item != null) {
        setString("receiptType", item.getValue());
		}
    }
    /**
     * Object:收据打印单's 记账联预览地址property 
     */
    public String getAccViewUrl()
    {
        return getString("accViewUrl");
    }
    public void setAccViewUrl(String item)
    {
        setString("accViewUrl", item);
    }
    /**
     * Object:收据打印单's 客户联预览地址property 
     */
    public String getCosViewUrl()
    {
        return getString("cosViewUrl");
    }
    public void setCosViewUrl(String item)
    {
        setString("cosViewUrl", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("56A6BF4D");
    }
}