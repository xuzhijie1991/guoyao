package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeCertificationInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractIncomeCertificationInfo()
    {
        this("id");
    }
    protected AbstractIncomeCertificationInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.businessbills.IncomeCertificationEntryCollection());
    }
    /**
     * Object: 进项认证单 's 合同编号 property 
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
     * Object: 进项认证单 's 公司 property 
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
     * Object:进项认证单's 签收日期property 
     */
    public java.util.Date getReceiveDate()
    {
        return getDate("receiveDate");
    }
    public void setReceiveDate(java.util.Date item)
    {
        setDate("receiveDate", item);
    }
    /**
     * Object:进项认证单's 发票类型property 
     */
    public com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum getInvoiceType()
    {
        return com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum.getEnum(getString("invoiceType"));
    }
    public void setInvoiceType(com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum item)
    {
		if (item != null) {
        setString("invoiceType", item.getValue());
		}
    }
    /**
     * Object:进项认证单's 销方公司property 
     */
    public String getTaxComName()
    {
        return getString("taxComName");
    }
    public void setTaxComName(String item)
    {
        setString("taxComName", item);
    }
    /**
     * Object:进项认证单's 销方公司识别号property 
     */
    public String getTaxComNumber()
    {
        return getString("taxComNumber");
    }
    public void setTaxComNumber(String item)
    {
        setString("taxComNumber", item);
    }
    /**
     * Object:进项认证单's 发票代码property 
     */
    public String getInvoiceTypeCode()
    {
        return getString("invoiceTypeCode");
    }
    public void setInvoiceTypeCode(String item)
    {
        setString("invoiceTypeCode", item);
    }
    /**
     * Object:进项认证单's 发票号property 
     */
    public String getInvoiceNumber()
    {
        return getString("invoiceNumber");
    }
    public void setInvoiceNumber(String item)
    {
        setString("invoiceNumber", item);
    }
    /**
     * Object:进项认证单's 是否起租property 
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
     * Object:进项认证单's 是否出表property 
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
     * Object:进项认证单's 是否封包property 
     */
    public boolean isIsPackage()
    {
        return getBoolean("isPackage");
    }
    public void setIsPackage(boolean item)
    {
        setBoolean("isPackage", item);
    }
    /**
     * Object: 进项认证单 's 发票明细 property 
     */
    public com.kingdee.eas.custom.businessbills.IncomeCertificationEntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.businessbills.IncomeCertificationEntryCollection)get("Entry");
    }
    /**
     * Object:进项认证单's 金额合计property 
     */
    public java.math.BigDecimal getTotalAmount_H()
    {
        return getBigDecimal("totalAmount_H");
    }
    public void setTotalAmount_H(java.math.BigDecimal item)
    {
        setBigDecimal("totalAmount_H", item);
    }
    /**
     * Object:进项认证单's 税额合计property 
     */
    public java.math.BigDecimal getTotalTaxAmount_H()
    {
        return getBigDecimal("totalTaxAmount_H");
    }
    public void setTotalTaxAmount_H(java.math.BigDecimal item)
    {
        setBigDecimal("totalTaxAmount_H", item);
    }
    /**
     * Object: 进项认证单 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostType_H()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costType_H");
    }
    public void setCostType_H(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costType_H", item);
    }
    /**
     * Object:进项认证单's 期次property 
     */
    public int getPeriodNumber_H()
    {
        return getInt("periodNumber_H");
    }
    public void setPeriodNumber_H(int item)
    {
        setInt("periodNumber_H", item);
    }
    /**
     * Object:进项认证单's 描述property 
     */
    public String getDescripiton_H()
    {
        return getString("descripiton_H");
    }
    public void setDescripiton_H(String item)
    {
        setString("descripiton_H", item);
    }
    /**
     * Object:进项认证单's 价税合计property 
     */
    public java.math.BigDecimal getTotalAdValorem_H()
    {
        return getBigDecimal("totalAdValorem_H");
    }
    public void setTotalAdValorem_H(java.math.BigDecimal item)
    {
        setBigDecimal("totalAdValorem_H", item);
    }
    /**
     * Object:进项认证单's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5A5F5ACA");
    }
}