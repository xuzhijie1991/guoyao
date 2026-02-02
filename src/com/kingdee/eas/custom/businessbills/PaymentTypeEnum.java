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
public class PaymentTypeEnum extends StringEnum
{
    public static final String RENT_VALUE = "1";//alias=租金
    public static final String POUNDAGE_VALUE = "2";//alias=手续费
    public static final String CONSULTINGFEES_VALUE = "3";//alias=咨询费
    public static final String INSURANCEFEE_VALUE = "4";//alias=保险费
    public static final String LEAVEPURPRICE_VALUE = "5";//alias=留购价款
    public static final String PENINTEREST_VALUE = "6";//alias=罚息
    public static final String ADVPAYMENT_VALUE = "7";//alias=预收款
    public static final String EQUIPMENTS_VALUE = "8";//alias=设备款

    public static final PaymentTypeEnum RENT = new PaymentTypeEnum("RENT", RENT_VALUE);
    public static final PaymentTypeEnum POUNDAGE = new PaymentTypeEnum("POUNDAGE", POUNDAGE_VALUE);
    public static final PaymentTypeEnum CONSULTINGFEES = new PaymentTypeEnum("CONSULTINGFEES", CONSULTINGFEES_VALUE);
    public static final PaymentTypeEnum INSURANCEFEE = new PaymentTypeEnum("INSURANCEFEE", INSURANCEFEE_VALUE);
    public static final PaymentTypeEnum LEAVEPURPRICE = new PaymentTypeEnum("LEAVEPURPRICE", LEAVEPURPRICE_VALUE);
    public static final PaymentTypeEnum PENINTEREST = new PaymentTypeEnum("PENINTEREST", PENINTEREST_VALUE);
    public static final PaymentTypeEnum ADVPAYMENT = new PaymentTypeEnum("ADVPAYMENT", ADVPAYMENT_VALUE);
    public static final PaymentTypeEnum EQUIPMENTS = new PaymentTypeEnum("EQUIPMENTS", EQUIPMENTS_VALUE);

    /**
     * construct function
     * @param String paymentTypeEnum
     */
    private PaymentTypeEnum(String name, String paymentTypeEnum)
    {
        super(name, paymentTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static PaymentTypeEnum getEnum(String paymentTypeEnum)
    {
        return (PaymentTypeEnum)getEnum(PaymentTypeEnum.class, paymentTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(PaymentTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(PaymentTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(PaymentTypeEnum.class);
    }
}