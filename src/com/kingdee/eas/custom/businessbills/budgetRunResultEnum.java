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
public class budgetRunResultEnum extends StringEnum
{
    public static final String SUCCESS_VALUE = "0";//alias=成功
    public static final String FAIL_VALUE = "1";//alias=失败
    public static final String OTHER_VALUE = "2";//alias=其他

    public static final budgetRunResultEnum SUCCESS = new budgetRunResultEnum("SUCCESS", SUCCESS_VALUE);
    public static final budgetRunResultEnum FAIL = new budgetRunResultEnum("FAIL", FAIL_VALUE);
    public static final budgetRunResultEnum OTHER = new budgetRunResultEnum("OTHER", OTHER_VALUE);

    /**
     * construct function
     * @param String budgetRunResultEnum
     */
    private budgetRunResultEnum(String name, String budgetRunResultEnum)
    {
        super(name, budgetRunResultEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static budgetRunResultEnum getEnum(String budgetRunResultEnum)
    {
        return (budgetRunResultEnum)getEnum(budgetRunResultEnum.class, budgetRunResultEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(budgetRunResultEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(budgetRunResultEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(budgetRunResultEnum.class);
    }
}