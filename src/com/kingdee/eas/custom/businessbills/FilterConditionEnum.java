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
public class FilterConditionEnum extends StringEnum
{
    public static final String EQUALS_VALUE = "1";//alias=等于
    public static final String LIKE_VALUE = "2";//alias=类似
    public static final String NOEQUALS_VALUE = "3";//alias=不等于
    public static final String NOLIKE_VALUE = "4";//alias=不类似

    public static final FilterConditionEnum EQUALS = new FilterConditionEnum("EQUALS", EQUALS_VALUE);
    public static final FilterConditionEnum LIKE = new FilterConditionEnum("LIKE", LIKE_VALUE);
    public static final FilterConditionEnum NOEQUALS = new FilterConditionEnum("NOEQUALS", NOEQUALS_VALUE);
    public static final FilterConditionEnum NOLIKE = new FilterConditionEnum("NOLIKE", NOLIKE_VALUE);

    /**
     * construct function
     * @param String filterConditionEnum
     */
    private FilterConditionEnum(String name, String filterConditionEnum)
    {
        super(name, filterConditionEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static FilterConditionEnum getEnum(String filterConditionEnum)
    {
        return (FilterConditionEnum)getEnum(FilterConditionEnum.class, filterConditionEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(FilterConditionEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(FilterConditionEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(FilterConditionEnum.class);
    }
}