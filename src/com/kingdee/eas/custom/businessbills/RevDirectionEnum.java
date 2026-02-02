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
public class RevDirectionEnum extends StringEnum
{
    public static final String PROCEEDS_VALUE = "1";//alias=收款
    public static final String PAYMENT_VALUE = "2";//alias=付款
    public static final String PAYMENT_DEDUCTION_VALUE = "3";//alias=付款（抵扣）

    public static final RevDirectionEnum PROCEEDS = new RevDirectionEnum("PROCEEDS", PROCEEDS_VALUE);
    public static final RevDirectionEnum PAYMENT = new RevDirectionEnum("PAYMENT", PAYMENT_VALUE);
    public static final RevDirectionEnum PAYMENT_deduction = new RevDirectionEnum("PAYMENT_deduction", PAYMENT_DEDUCTION_VALUE);

    /**
     * construct function
     * @param String revDirectionEnum
     */
    private RevDirectionEnum(String name, String revDirectionEnum)
    {
        super(name, revDirectionEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static RevDirectionEnum getEnum(String revDirectionEnum)
    {
        return (RevDirectionEnum)getEnum(RevDirectionEnum.class, revDirectionEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(RevDirectionEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(RevDirectionEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(RevDirectionEnum.class);
    }
}