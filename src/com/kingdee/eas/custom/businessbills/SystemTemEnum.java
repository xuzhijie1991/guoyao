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
public class SystemTemEnum extends StringEnum
{
    public static final String EAS_VALUE = "1";//alias=EAS
    public static final String INVCLOUD_VALUE = "2";//alias=·¢Æ±ÔÆ
    public static final String ELEASING_VALUE = "3";//alias=×âÁÞÏµÍ³

    public static final SystemTemEnum EAS = new SystemTemEnum("EAS", EAS_VALUE);
    public static final SystemTemEnum INVCLOUD = new SystemTemEnum("INVCLOUD", INVCLOUD_VALUE);
    public static final SystemTemEnum ELEASING = new SystemTemEnum("ELEASING", ELEASING_VALUE);

    /**
     * construct function
     * @param String systemTemEnum
     */
    private SystemTemEnum(String name, String systemTemEnum)
    {
        super(name, systemTemEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static SystemTemEnum getEnum(String systemTemEnum)
    {
        return (SystemTemEnum)getEnum(SystemTemEnum.class, systemTemEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(SystemTemEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(SystemTemEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(SystemTemEnum.class);
    }
}