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
public class PayTypeEnum extends StringEnum
{
    public static final String NULL_VALUE = "0";//alias= 
    public static final String PAYCAP_VALUE = "10";//alias=»¹±¾
    public static final String PAYINT_VALUE = "20";//alias=¸¶Ï¢

    public static final PayTypeEnum NULL = new PayTypeEnum("NULL", NULL_VALUE);
    public static final PayTypeEnum PAYCAP = new PayTypeEnum("PAYCAP", PAYCAP_VALUE);
    public static final PayTypeEnum PAYINT = new PayTypeEnum("PAYINT", PAYINT_VALUE);

    /**
     * construct function
     * @param String payTypeEnum
     */
    private PayTypeEnum(String name, String payTypeEnum)
    {
        super(name, payTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static PayTypeEnum getEnum(String payTypeEnum)
    {
        return (PayTypeEnum)getEnum(PayTypeEnum.class, payTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(PayTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(PayTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(PayTypeEnum.class);
    }
}