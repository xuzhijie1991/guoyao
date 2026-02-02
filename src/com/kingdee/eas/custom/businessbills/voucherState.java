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
public class voucherState extends StringEnum
{
    public static final String VOUCHERED_VALUE = "1";//alias=已制证
    public static final String PRO_VALUE = "2";//alias=预制证
    public static final String DELETE_VALUE = "4";//alias=作废
    public static final String ALL_VALUE = "3";//alias=全部

    public static final voucherState vouchered = new voucherState("vouchered", VOUCHERED_VALUE);
    public static final voucherState pro = new voucherState("pro", PRO_VALUE);
    public static final voucherState delete = new voucherState("delete", DELETE_VALUE);
    public static final voucherState all = new voucherState("all", ALL_VALUE);

    /**
     * construct function
     * @param String voucherState
     */
    private voucherState(String name, String voucherState)
    {
        super(name, voucherState);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static voucherState getEnum(String voucherState)
    {
        return (voucherState)getEnum(voucherState.class, voucherState);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(voucherState.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(voucherState.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(voucherState.class);
    }
}