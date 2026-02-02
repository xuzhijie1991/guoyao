package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInvoiceMappingMoreInvoiceEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractInvoiceMappingMoreInvoiceEntryInfo()
    {
        this("id");
    }
    protected AbstractInvoiceMappingMoreInvoiceEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 开票任务限额拆分 's null property 
     */
    public com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo getParent()
    {
        return (com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bizinterface.InvoiceMappingInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:开票任务限额拆分's 开票申请单IDproperty 
     */
    public String getInvoiceReqID()
    {
        return getString("InvoiceReqID");
    }
    public void setInvoiceReqID(String item)
    {
        setString("InvoiceReqID", item);
    }
    /**
     * Object:开票任务限额拆分's 开票单IDproperty 
     */
    public String getInvoiceID()
    {
        return getString("InvoiceID");
    }
    public void setInvoiceID(String item)
    {
        setString("InvoiceID", item);
    }
    /**
     * Object:开票任务限额拆分's 发票代码property 
     */
    public String getInvoiceDone_Code()
    {
        return getString("InvoiceDone_Code");
    }
    public void setInvoiceDone_Code(String item)
    {
        setString("InvoiceDone_Code", item);
    }
    /**
     * Object:开票任务限额拆分's 发票号码property 
     */
    public String getInvoiceDone_Number()
    {
        return getString("InvoiceDone_Number");
    }
    public void setInvoiceDone_Number(String item)
    {
        setString("InvoiceDone_Number", item);
    }
    /**
     * Object:开票任务限额拆分's 发票下载地址（电子发票专用）property 
     */
    public String getInvoiceDownloadURL()
    {
        return getString("InvoiceDownloadURL");
    }
    public void setInvoiceDownloadURL(String item)
    {
        setString("InvoiceDownloadURL", item);
    }
    /**
     * Object:开票任务限额拆分's 收据打印单IDproperty 
     */
    public String getReceiptPrintBillID()
    {
        return getString("ReceiptPrintBillID");
    }
    public void setReceiptPrintBillID(String item)
    {
        setString("ReceiptPrintBillID", item);
    }
    /**
     * Object:开票任务限额拆分's 开票申请单创建时间property 
     */
    public java.util.Date getInvoiceReqCreatTime()
    {
        return getDate("InvoiceReqCreatTime");
    }
    public void setInvoiceReqCreatTime(java.util.Date item)
    {
        setDate("InvoiceReqCreatTime", item);
    }
    /**
     * Object:开票任务限额拆分's 开票单创建时间property 
     */
    public java.util.Date getInvoiceCreatTime()
    {
        return getDate("InvoiceCreatTime");
    }
    public void setInvoiceCreatTime(java.util.Date item)
    {
        setDate("InvoiceCreatTime", item);
    }
    /**
     * Object:开票任务限额拆分's 开票完成时间property 
     */
    public java.util.Date getInvoiceDoneCreatTime()
    {
        return getDate("InvoiceDoneCreatTime");
    }
    public void setInvoiceDoneCreatTime(java.util.Date item)
    {
        setDate("InvoiceDoneCreatTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("DB272838");
    }
}