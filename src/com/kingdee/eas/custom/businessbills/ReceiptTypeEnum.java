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
public class ReceiptTypeEnum extends StringEnum
{
    public static final String ORDINARY_RECEIPT_VALUE = "0";//alias=普通收据
    public static final String ELECTRONIC_RECEIPT_VALUE = "1";//alias=电子收据

    public static final ReceiptTypeEnum ORDINARY_RECEIPT = new ReceiptTypeEnum("ORDINARY_RECEIPT", ORDINARY_RECEIPT_VALUE);
    public static final ReceiptTypeEnum ELECTRONIC_RECEIPT = new ReceiptTypeEnum("ELECTRONIC_RECEIPT", ELECTRONIC_RECEIPT_VALUE);

    /**
     * construct function
     * @param String receiptTypeEnum
     */
    private ReceiptTypeEnum(String name, String receiptTypeEnum)
    {
        super(name, receiptTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static ReceiptTypeEnum getEnum(String receiptTypeEnum)
    {
        return (ReceiptTypeEnum)getEnum(ReceiptTypeEnum.class, receiptTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(ReceiptTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(ReceiptTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(ReceiptTypeEnum.class);
    }
}