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
public class SucceedEnum extends StringEnum
{
    public static final String SUCCEED_VALUE = "SUCCEED";//alias=³É¹¦
    public static final String FAIL_VALUE = "FAIL";//alias=Ê§°Ü

    public static final SucceedEnum SUCCEED = new SucceedEnum("SUCCEED", SUCCEED_VALUE);
    public static final SucceedEnum FAIL = new SucceedEnum("FAIL", FAIL_VALUE);

    /**
     * construct function
     * @param String succeedEnum
     */
    private SucceedEnum(String name, String succeedEnum)
    {
        super(name, succeedEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static SucceedEnum getEnum(String succeedEnum)
    {
        return (SucceedEnum)getEnum(SucceedEnum.class, succeedEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(SucceedEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(SucceedEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(SucceedEnum.class);
    }
}