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
public class StringCodeEnum extends StringEnum
{
    public static final String ISO88591_VALUE = "ISO-8859-1";//alias=ISO-8859-1
    public static final String ISO88592_VALUE = "ISO-8859-1";//alias=ISO-8859-2
    public static final String GB2312_VALUE = "GB2312";//alias=GB2312
    public static final String UTF8_VALUE = "UTF-8";//alias=UTF-8
    public static final String UTF16_VALUE = "UTF-16";//alias=UTF-16

    public static final StringCodeEnum ISO88591 = new StringCodeEnum("ISO88591", ISO88591_VALUE);
    public static final StringCodeEnum ISO88592 = new StringCodeEnum("ISO88592", ISO88592_VALUE);
    public static final StringCodeEnum GB2312 = new StringCodeEnum("GB2312", GB2312_VALUE);
    public static final StringCodeEnum UTF8 = new StringCodeEnum("UTF8", UTF8_VALUE);
    public static final StringCodeEnum UTF16 = new StringCodeEnum("UTF16", UTF16_VALUE);

    /**
     * construct function
     * @param String stringCodeEnum
     */
    private StringCodeEnum(String name, String stringCodeEnum)
    {
        super(name, stringCodeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static StringCodeEnum getEnum(String stringCodeEnum)
    {
        return (StringCodeEnum)getEnum(StringCodeEnum.class, stringCodeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(StringCodeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(StringCodeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(StringCodeEnum.class);
    }
}