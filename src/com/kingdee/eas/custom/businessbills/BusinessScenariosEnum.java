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
public class BusinessScenariosEnum extends StringEnum
{
    public static final String MARGINDEDUCTION_VALUE = "1";//alias=保证金抵扣
    public static final String RENTREV_VALUE = "2";//alias=租金核销
    public static final String FUNDREV_VALUE = "3";//alias=资金收款
    public static final String FIRSTDELIVERY_VALUE = "4";//alias=首次投放
    public static final String FUNDPAY_VALUE = "5";//alias=资金付款
    public static final String BANKADVANCE_VALUE = "6";//alias=网银预收
    public static final String BANKREFUND_VALUE = "7";//alias=网银退还

    public static final BusinessScenariosEnum marginDeduction = new BusinessScenariosEnum("marginDeduction", MARGINDEDUCTION_VALUE);
    public static final BusinessScenariosEnum rentRev = new BusinessScenariosEnum("rentRev", RENTREV_VALUE);
    public static final BusinessScenariosEnum fundRev = new BusinessScenariosEnum("fundRev", FUNDREV_VALUE);
    public static final BusinessScenariosEnum firstDelivery = new BusinessScenariosEnum("firstDelivery", FIRSTDELIVERY_VALUE);
    public static final BusinessScenariosEnum fundPay = new BusinessScenariosEnum("fundPay", FUNDPAY_VALUE);
    public static final BusinessScenariosEnum bankAdvance = new BusinessScenariosEnum("bankAdvance", BANKADVANCE_VALUE);
    public static final BusinessScenariosEnum bankRefund = new BusinessScenariosEnum("bankRefund", BANKREFUND_VALUE);

    /**
     * construct function
     * @param String businessScenariosEnum
     */
    private BusinessScenariosEnum(String name, String businessScenariosEnum)
    {
        super(name, businessScenariosEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static BusinessScenariosEnum getEnum(String businessScenariosEnum)
    {
        return (BusinessScenariosEnum)getEnum(BusinessScenariosEnum.class, businessScenariosEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(BusinessScenariosEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(BusinessScenariosEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(BusinessScenariosEnum.class);
    }
}