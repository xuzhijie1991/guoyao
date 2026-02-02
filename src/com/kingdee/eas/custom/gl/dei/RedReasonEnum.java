/**
 * output package name
 */
package com.kingdee.eas.custom.gl.dei;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class RedReasonEnum extends StringEnum
{
    public static final String XHTH_VALUE = "1";//alias=销货退回
    public static final String KPYW_VALUE = "2";//alias=开票有误
    public static final String FWZZ_VALUE = "3";//alias=服务终止
    public static final String XSZR_VALUE = "4";//alias=销售折让
    public static final String OTHER_VALUE = "99";//alias=其他

    public static final RedReasonEnum XHTH = new RedReasonEnum("XHTH", XHTH_VALUE);
    public static final RedReasonEnum KPYW = new RedReasonEnum("KPYW", KPYW_VALUE);
    public static final RedReasonEnum FWZZ = new RedReasonEnum("FWZZ", FWZZ_VALUE);
    public static final RedReasonEnum XSZR = new RedReasonEnum("XSZR", XSZR_VALUE);
    public static final RedReasonEnum OTHER = new RedReasonEnum("OTHER", OTHER_VALUE);

    /**
     * construct function
     * @param String redReasonEnum
     */
    private RedReasonEnum(String name, String redReasonEnum)
    {
        super(name, redReasonEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static RedReasonEnum getEnum(String redReasonEnum)
    {
        return (RedReasonEnum)getEnum(RedReasonEnum.class, redReasonEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(RedReasonEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(RedReasonEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(RedReasonEnum.class);
    }
}