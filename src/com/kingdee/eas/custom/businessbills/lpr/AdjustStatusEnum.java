/**
 * output package name
 */
package com.kingdee.eas.custom.businessbills.lpr;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class AdjustStatusEnum extends StringEnum
{
    public static final String SUCCESS_VALUE = "0";//alias=调整成功
    public static final String FAIL_VALUE = "1";//alias=调整失败

    public static final AdjustStatusEnum SUCCESS = new AdjustStatusEnum("SUCCESS", SUCCESS_VALUE);
    public static final AdjustStatusEnum FAIL = new AdjustStatusEnum("FAIL", FAIL_VALUE);

    /**
     * construct function
     * @param String adjustStatusEnum
     */
    private AdjustStatusEnum(String name, String adjustStatusEnum)
    {
        super(name, adjustStatusEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static AdjustStatusEnum getEnum(String adjustStatusEnum)
    {
        return (AdjustStatusEnum)getEnum(AdjustStatusEnum.class, adjustStatusEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(AdjustStatusEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(AdjustStatusEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(AdjustStatusEnum.class);
    }
}