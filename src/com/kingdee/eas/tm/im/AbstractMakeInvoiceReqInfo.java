package com.kingdee.eas.tm.im;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractMakeInvoiceReqInfo extends com.kingdee.eas.framework.BillBaseInfo implements Serializable 
{
    public AbstractMakeInvoiceReqInfo()
    {
        this("id");
    }
    protected AbstractMakeInvoiceReqInfo(String pkField)
    {
        super(pkField);
        put("entries", new com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection());
    }
    /**
     * Object: 开票申请单 's 分录 property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection getEntries()
    {
        return (com.kingdee.eas.tm.im.MakeInvoiceReqEntryCollection)get("entries");
    }
    /**
     * Object: 开票申请单 's 往来类型 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo getAsstActType()
    {
        return (com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo)get("asstActType");
    }
    public void setAsstActType(com.kingdee.eas.basedata.master.auxacct.AsstActTypeInfo item)
    {
        put("asstActType", item);
    }
    /**
     * Object:开票申请单's 往来户IDproperty 
     */
    public String getAsstActID()
    {
        return getString("asstActID");
    }
    public void setAsstActID(String item)
    {
        setString("asstActID", item);
    }
    /**
     * Object:开票申请单's 往来户编码property 
     */
    public String getAsstActNumber()
    {
        return getString("asstActNumber");
    }
    public void setAsstActNumber(String item)
    {
        setString("asstActNumber", item);
    }
    /**
     * Object:开票申请单's 往来户名称property 
     */
    public String getAsstActName()
    {
        return getString("asstActName");
    }
    public void setAsstActName(String item)
    {
        setString("asstActName", item);
    }
    /**
     * Object:开票申请单's 来源系统property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqSrcSystem getSrcSystem()
    {
        return com.kingdee.eas.tm.im.MakeInvoiceReqSrcSystem.getEnum(getInt("srcSystem"));
    }
    public void setSrcSystem(com.kingdee.eas.tm.im.MakeInvoiceReqSrcSystem item)
    {
		if (item != null) {
        setInt("srcSystem", item.getValue());
		}
    }
    /**
     * Object:开票申请单's 单据状态property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum getStatus()
    {
        return com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum.getEnum(getInt("status"));
    }
    public void setStatus(com.kingdee.eas.tm.im.MakeInvoiceReqStatusEnum item)
    {
		if (item != null) {
        setInt("status", item.getValue());
		}
    }
    /**
     * Object: 开票申请单 's 币别 property 
     */
    public com.kingdee.eas.basedata.assistant.CurrencyInfo getCurrency()
    {
        return (com.kingdee.eas.basedata.assistant.CurrencyInfo)get("currency");
    }
    public void setCurrency(com.kingdee.eas.basedata.assistant.CurrencyInfo item)
    {
        put("currency", item);
    }
    /**
     * Object:开票申请单's 汇率property 
     */
    public java.math.BigDecimal getExchangeRate()
    {
        return getBigDecimal("exchangeRate");
    }
    public void setExchangeRate(java.math.BigDecimal item)
    {
        setBigDecimal("exchangeRate", item);
    }
    /**
     * Object:开票申请单's 含税property 
     */
    public boolean isIsInTax()
    {
        return getBoolean("isInTax");
    }
    public void setIsInTax(boolean item)
    {
        setBoolean("isInTax", item);
    }
    /**
     * Object:开票申请单's 税额property 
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
     * Object:开票申请单's 税额本位币property 
     */
    public java.math.BigDecimal getTaxLocal()
    {
        return getBigDecimal("taxLocal");
    }
    public void setTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("taxLocal", item);
    }
    /**
     * Object:开票申请单's 不含税金额property 
     */
    public java.math.BigDecimal getPriceExcludingTax()
    {
        return getBigDecimal("priceExcludingTax");
    }
    public void setPriceExcludingTax(java.math.BigDecimal item)
    {
        setBigDecimal("priceExcludingTax", item);
    }
    /**
     * Object:开票申请单's 不含税金额本位币property 
     */
    public java.math.BigDecimal getPriceExcludingTaxLocal()
    {
        return getBigDecimal("priceExcludingTaxLocal");
    }
    public void setPriceExcludingTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("priceExcludingTaxLocal", item);
    }
    /**
     * Object:开票申请单's 价税合计property 
     */
    public java.math.BigDecimal getPriceIncludingTax()
    {
        return getBigDecimal("priceIncludingTax");
    }
    public void setPriceIncludingTax(java.math.BigDecimal item)
    {
        setBigDecimal("priceIncludingTax", item);
    }
    /**
     * Object:开票申请单's 价税合计本位币property 
     */
    public java.math.BigDecimal getPriceIncludingTaxLocal()
    {
        return getBigDecimal("priceIncludingTaxLocal");
    }
    public void setPriceIncludingTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("priceIncludingTaxLocal", item);
    }
    /**
     * Object:开票申请单's 已价税分离property 
     */
    public boolean isIsMakeInvoiceReq()
    {
        return getBoolean("isMakeInvoiceReq");
    }
    public void setIsMakeInvoiceReq(boolean item)
    {
        setBoolean("isMakeInvoiceReq", item);
    }
    /**
     * Object:开票申请单's 审核时间property 
     */
    public java.sql.Timestamp getAuditTime()
    {
        return getTimestamp("auditTime");
    }
    public void setAuditTime(java.sql.Timestamp item)
    {
        setTimestamp("auditTime", item);
    }
    /**
     * Object:开票申请单's 来源单据类型property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqBillTypeEnum getSourceBillType()
    {
        return com.kingdee.eas.tm.im.MakeInvoiceReqBillTypeEnum.getEnum(getString("sourceBillType"));
    }
    public void setSourceBillType(com.kingdee.eas.tm.im.MakeInvoiceReqBillTypeEnum item)
    {
		if (item != null) {
        setString("sourceBillType", item.getValue());
		}
    }
    /**
     * Object:开票申请单's 源单据编码property 
     */
    public String getSourceBillNumber()
    {
        return getString("sourceBillNumber");
    }
    public void setSourceBillNumber(String item)
    {
        setString("sourceBillNumber", item);
    }
    /**
     * Object:开票申请单's 已生成开票单property 
     */
    public boolean isIsMakeInoviced()
    {
        return getBoolean("isMakeInoviced");
    }
    public void setIsMakeInoviced(boolean item)
    {
        setBoolean("isMakeInoviced", item);
    }
    /**
     * Object:开票申请单's 已开发票property 
     */
    public boolean isIsInvoiced()
    {
        return getBoolean("isInvoiced");
    }
    public void setIsInvoiced(boolean item)
    {
        setBoolean("isInvoiced", item);
    }
    /**
     * Object:开票申请单's 发票类型property 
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
     * Object:开票申请单's 发票代码property 
     */
    public String getInvoiceCode()
    {
        return getString("invoiceCode");
    }
    public void setInvoiceCode(String item)
    {
        setString("invoiceCode", item);
    }
    /**
     * Object:开票申请单's 发票号码property 
     */
    public String getInvoiceNo()
    {
        return getString("invoiceNo");
    }
    public void setInvoiceNo(String item)
    {
        setString("invoiceNo", item);
    }
    /**
     * Object:开票申请单's 已开发票金额property 
     */
    public java.math.BigDecimal getInvoicedAmt()
    {
        return getBigDecimal("invoicedAmt");
    }
    public void setInvoicedAmt(java.math.BigDecimal item)
    {
        setBigDecimal("invoicedAmt", item);
    }
    /**
     * Object:开票申请单's 开票日期property 
     */
    public java.util.Date getInvoiceDate()
    {
        return getDate("invoiceDate");
    }
    public void setInvoiceDate(java.util.Date item)
    {
        setDate("invoiceDate", item);
    }
    /**
     * Object:开票申请单's 开票名称property 
     */
    public String getRecOrgName()
    {
        return getString("recOrgName");
    }
    public void setRecOrgName(String item)
    {
        setString("recOrgName", item);
    }
    /**
     * Object:开票申请单's 纳税人识别号property 
     */
    public String getTaxNumber()
    {
        return getString("taxNumber");
    }
    public void setTaxNumber(String item)
    {
        setString("taxNumber", item);
    }
    /**
     * Object:开票申请单's 地址、电话property 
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
     * Object:开票申请单's 开户行及账号property 
     */
    public String getBankAccount()
    {
        return getString("bankAccount");
    }
    public void setBankAccount(String item)
    {
        setString("bankAccount", item);
    }
    /**
     * Object:开票申请单's 需要邮寄property 
     */
    public boolean isIsMail()
    {
        return getBoolean("isMail");
    }
    public void setIsMail(boolean item)
    {
        setBoolean("isMail", item);
    }
    /**
     * Object:开票申请单's 收票人property 
     */
    public String getDisInvoicer()
    {
        return getString("disInvoicer");
    }
    public void setDisInvoicer(String item)
    {
        setString("disInvoicer", item);
    }
    /**
     * Object:开票申请单's 收票电话property 
     */
    public String getRecBillPhone()
    {
        return getString("recBillPhone");
    }
    public void setRecBillPhone(String item)
    {
        setString("recBillPhone", item);
    }
    /**
     * Object:开票申请单's 收票单位名称property 
     */
    public String getRecBillComName()
    {
        return getString("recBillComName");
    }
    public void setRecBillComName(String item)
    {
        setString("recBillComName", item);
    }
    /**
     * Object:开票申请单's 收票地址property 
     */
    public String getRecBillAdress()
    {
        return getString("recBillAdress");
    }
    public void setRecBillAdress(String item)
    {
        setString("recBillAdress", item);
    }
    /**
     * Object:开票申请单's 邮政编码property 
     */
    public String getMailNumber()
    {
        return getString("mailNumber");
    }
    public void setMailNumber(String item)
    {
        setString("mailNumber", item);
    }
    /**
     * Object:开票申请单's 收票邮箱property 
     */
    public String getRecBillEmail()
    {
        return getString("recBillEmail");
    }
    public void setRecBillEmail(String item)
    {
        setString("recBillEmail", item);
    }
    /**
     * Object:开票申请单's 快递公司property 
     */
    public String getExpressCompany()
    {
        return getString("expressCompany");
    }
    public void setExpressCompany(String item)
    {
        setString("expressCompany", item);
    }
    /**
     * Object:开票申请单's 快递单号property 
     */
    public String getExpressBillNum()
    {
        return getString("expressBillNum");
    }
    public void setExpressBillNum(String item)
    {
        setString("expressBillNum", item);
    }
    /**
     * Object:开票申请单's 邮寄日期property 
     */
    public java.util.Date getMailDate()
    {
        return getDate("mailDate");
    }
    public void setMailDate(java.util.Date item)
    {
        setDate("mailDate", item);
    }
    /**
     * Object:开票申请单's 计划开票日期property 
     */
    public java.util.Date getPlanInvoiceDate()
    {
        return getDate("planInvoiceDate");
    }
    public void setPlanInvoiceDate(java.util.Date item)
    {
        setDate("planInvoiceDate", item);
    }
    /**
     * Object: 开票申请单 's 作废人 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getDeletedUser()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("deletedUser");
    }
    public void setDeletedUser(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("deletedUser", item);
    }
    /**
     * Object:开票申请单's 作废时间property 
     */
    public java.sql.Timestamp getDeletedTime()
    {
        return getTimestamp("deletedTime");
    }
    public void setDeletedTime(java.sql.Timestamp item)
    {
        setTimestamp("deletedTime", item);
    }
    /**
     * Object:开票申请单's 计量单位来源property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqUnitSourceEnum getUnitSource()
    {
        return com.kingdee.eas.tm.im.MakeInvoiceReqUnitSourceEnum.getEnum(getInt("unitSource"));
    }
    public void setUnitSource(com.kingdee.eas.tm.im.MakeInvoiceReqUnitSourceEnum item)
    {
		if (item != null) {
        setInt("unitSource", item.getValue());
		}
    }
    /**
     * Object:开票申请单's 整单关联算法property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqBillRelationOptionEnum getBillRelationOption()
    {
        return com.kingdee.eas.tm.im.MakeInvoiceReqBillRelationOptionEnum.getEnum(getInt("billRelationOption"));
    }
    public void setBillRelationOption(com.kingdee.eas.tm.im.MakeInvoiceReqBillRelationOptionEnum item)
    {
		if (item != null) {
        setInt("billRelationOption", item.getValue());
		}
    }
    /**
     * Object:开票申请单's 开票备注property 
     */
    public String getAbstractName()
    {
        return getString("abstractName");
    }
    public void setAbstractName(String item)
    {
        setString("abstractName", item);
    }
    /**
     * Object:开票申请单's 价外税property 
     */
    public boolean isIsPriceWithoutTax()
    {
        return getBoolean("isPriceWithoutTax");
    }
    public void setIsPriceWithoutTax(boolean item)
    {
        setBoolean("isPriceWithoutTax", item);
    }
    /**
     * Object:开票申请单's 收购发票property 
     */
    public boolean isIsPurchaseInvoice()
    {
        return getBoolean("isPurchaseInvoice");
    }
    public void setIsPurchaseInvoice(boolean item)
    {
        setBoolean("isPurchaseInvoice", item);
    }
    /**
     * Object:开票申请单's 折算方式property 
     */
    public com.kingdee.eas.basedata.assistant.ConvertModeEnum getConvertMode()
    {
        return com.kingdee.eas.basedata.assistant.ConvertModeEnum.getEnum(getInt("convertMode"));
    }
    public void setConvertMode(com.kingdee.eas.basedata.assistant.ConvertModeEnum item)
    {
		if (item != null) {
        setInt("convertMode", item.getValue());
		}
    }
    /**
     * Object: 开票申请单 's 人员 property 
     */
    public com.kingdee.eas.basedata.person.PersonInfo getPerson()
    {
        return (com.kingdee.eas.basedata.person.PersonInfo)get("person");
    }
    public void setPerson(com.kingdee.eas.basedata.person.PersonInfo item)
    {
        put("person", item);
    }
    /**
     * Object:开票申请单's 人员property 
     */
    public String getPersontxt()
    {
        return getString("persontxt");
    }
    public void setPersontxt(String item)
    {
        setString("persontxt", item);
    }
    /**
     * Object:开票申请单's 红冲原因property 
     */
    public String getRedRuReason()
    {
        return getString("redRuReason");
    }
    public void setRedRuReason(String item)
    {
        setString("redRuReason", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("AC368D2D");
    }
}