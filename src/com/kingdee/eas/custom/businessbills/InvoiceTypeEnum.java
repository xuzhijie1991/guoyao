/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class InvoiceTypeEnum extends StringEnum
{
    public static final String RECEIVED_VALUE = "0";//alias=已接收
    public static final String CREAT_INVOICEREQ_VALUE = "1";//alias=已生成开票申请单
    public static final String CREAT_RECEIPTPRINT_VALUE = "2";//alias=已生成收据打印单
    public static final String CREAT_INVOICE_VALUE = "3";//alias=已生成开票单
    public static final String INVOICED_VALUE = "4";//alias=已开票
    public static final String RETURN_VALUE = "5";//alias=已返回
    public static final String REVOKE_VALUE = "6";//alias=已撤销
    public static final String REVOID_VALUE = "7";//alias=已作废
    public static final String CREAT_REDINVOICE_VALUE = "8";//alias=已生成红字开票单

    public static final InvoiceTypeEnum RECEIVED = new InvoiceTypeEnum("RECEIVED", RECEIVED_VALUE);
    public static final InvoiceTypeEnum CREAT_INVOICEREQ = new InvoiceTypeEnum("CREAT_INVOICEREQ", CREAT_INVOICEREQ_VALUE);
    public static final InvoiceTypeEnum CREAT_RECEIPTPRINT = new InvoiceTypeEnum("CREAT_RECEIPTPRINT", CREAT_RECEIPTPRINT_VALUE);
    public static final InvoiceTypeEnum CREAT_INVOICE = new InvoiceTypeEnum("CREAT_INVOICE", CREAT_INVOICE_VALUE);
    public static final InvoiceTypeEnum INVOICED = new InvoiceTypeEnum("INVOICED", INVOICED_VALUE);
    public static final InvoiceTypeEnum RETURN = new InvoiceTypeEnum("RETURN", RETURN_VALUE);
    public static final InvoiceTypeEnum REVOKE = new InvoiceTypeEnum("REVOKE", REVOKE_VALUE);
    public static final InvoiceTypeEnum REVOID = new InvoiceTypeEnum("REVOID", REVOID_VALUE);
    public static final InvoiceTypeEnum CREAT_REDINVOICE = new InvoiceTypeEnum("CREAT_REDINVOICE", CREAT_REDINVOICE_VALUE);

    /**
     * construct function
     * @param String invoiceTypeEnum
     */
    private InvoiceTypeEnum(String name, String invoiceTypeEnum)
    {
        super(name, invoiceTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static InvoiceTypeEnum getEnum(String invoiceTypeEnum)
    {
        return (InvoiceTypeEnum)getEnum(InvoiceTypeEnum.class, invoiceTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(InvoiceTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(InvoiceTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(InvoiceTypeEnum.class);
    }
}