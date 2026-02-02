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
public class VoucherDateTemEnum extends StringEnum
{
    public static final String PROCESSDATE_VALUE = "1";//alias=流程日期
    public static final String BACKDATE_VALUE = "2";//alias=银行日期

    public static final VoucherDateTemEnum PROCESSDATE = new VoucherDateTemEnum("PROCESSDATE", PROCESSDATE_VALUE);
    public static final VoucherDateTemEnum BACKDATE = new VoucherDateTemEnum("BACKDATE", BACKDATE_VALUE);

    /**
     * construct function
     * @param String voucherDateTemEnum
     */
    private VoucherDateTemEnum(String name, String voucherDateTemEnum)
    {
        super(name, voucherDateTemEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static VoucherDateTemEnum getEnum(String voucherDateTemEnum)
    {
        return (VoucherDateTemEnum)getEnum(VoucherDateTemEnum.class, voucherDateTemEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(VoucherDateTemEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(VoucherDateTemEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(VoucherDateTemEnum.class);
    }
}