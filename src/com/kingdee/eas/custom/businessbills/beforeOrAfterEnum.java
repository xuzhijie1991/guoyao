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
public class beforeOrAfterEnum extends StringEnum
{
    public static final String BEFORE_VALUE = "0";//alias=Æð×âÈÕ
    public static final String AFTER_VALUE = "1";//alias=-

    public static final beforeOrAfterEnum before = new beforeOrAfterEnum("before", BEFORE_VALUE);
    public static final beforeOrAfterEnum after = new beforeOrAfterEnum("after", AFTER_VALUE);

    /**
     * construct function
     * @param String beforeOrAfterEnum
     */
    private beforeOrAfterEnum(String name, String beforeOrAfterEnum)
    {
        super(name, beforeOrAfterEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static beforeOrAfterEnum getEnum(String beforeOrAfterEnum)
    {
        return (beforeOrAfterEnum)getEnum(beforeOrAfterEnum.class, beforeOrAfterEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(beforeOrAfterEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(beforeOrAfterEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(beforeOrAfterEnum.class);
    }
}