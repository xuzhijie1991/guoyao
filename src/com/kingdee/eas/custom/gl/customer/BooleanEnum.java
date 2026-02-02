/**
 * output package name
 */
package com.kingdee.eas.custom.gl.customer;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class BooleanEnum extends StringEnum
{
    public static final String FALSE_VALUE = "false";//alias=·ñ
    public static final String TRUE_VALUE = "true";//alias=ÊÇ

    public static final BooleanEnum FALSE = new BooleanEnum("FALSE", FALSE_VALUE);
    public static final BooleanEnum TRUE = new BooleanEnum("TRUE", TRUE_VALUE);

    /**
     * construct function
     * @param String booleanEnum
     */
    private BooleanEnum(String name, String booleanEnum)
    {
        super(name, booleanEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static BooleanEnum getEnum(String booleanEnum)
    {
        return (BooleanEnum)getEnum(BooleanEnum.class, booleanEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(BooleanEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(BooleanEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(BooleanEnum.class);
    }
}