/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class ExpenseKindEnum extends StringEnum
{
    public static final String NULL_VALUE = "0";//alias= 
    public static final String ONE_VALUE = "10";//alias=一次性
    public static final String SHARE_VALUE = "20";//alias=分摊
    public static final String NONE_VALUE = "30";//alias=非费用

    public static final ExpenseKindEnum NULL = new ExpenseKindEnum("NULL", NULL_VALUE);
    public static final ExpenseKindEnum ONE = new ExpenseKindEnum("ONE", ONE_VALUE);
    public static final ExpenseKindEnum SHARE = new ExpenseKindEnum("SHARE", SHARE_VALUE);
    public static final ExpenseKindEnum NONE = new ExpenseKindEnum("NONE", NONE_VALUE);

    /**
     * construct function
     * @param String expenseKindEnum
     */
    private ExpenseKindEnum(String name, String expenseKindEnum)
    {
        super(name, expenseKindEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static ExpenseKindEnum getEnum(String expenseKindEnum)
    {
        return (ExpenseKindEnum)getEnum(ExpenseKindEnum.class, expenseKindEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(ExpenseKindEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(ExpenseKindEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(ExpenseKindEnum.class);
    }
}