/**
 * output package name
 */
package com.kingdee.eas.custom.commonutil.basedata;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class StatusEnum extends StringEnum
{
    public static final String SUCCESS_VALUE = "10";//alias=³É¹¦
    public static final String FAIL_VALUE = "20";//alias=Ê§°Ü

    public static final StatusEnum SUCCESS = new StatusEnum("SUCCESS", SUCCESS_VALUE);
    public static final StatusEnum FAIL = new StatusEnum("FAIL", FAIL_VALUE);

    /**
     * construct function
     * @param String statusEnum
     */
    private StatusEnum(String name, String statusEnum)
    {
        super(name, statusEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static StatusEnum getEnum(String statusEnum)
    {
        return (StatusEnum)getEnum(StatusEnum.class, statusEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(StatusEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(StatusEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(StatusEnum.class);
    }
}