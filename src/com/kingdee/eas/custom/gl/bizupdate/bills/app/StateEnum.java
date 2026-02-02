/**
 * output package name
 */
package com.kingdee.eas.custom.gl.bizupdate.bills.app;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class StateEnum extends StringEnum
{
    public static final String NULL_VALUE = "0";//alias=
    public static final String SUCCESS_VALUE = "10";//alias=³É¹¦
    public static final String FAIL_VALUE = "20";//alias=Ê§°Ü

    public static final StateEnum NULL = new StateEnum("NULL", NULL_VALUE);
    public static final StateEnum SUCCESS = new StateEnum("SUCCESS", SUCCESS_VALUE);
    public static final StateEnum FAIL = new StateEnum("FAIL", FAIL_VALUE);

    /**
     * construct function
     * @param String stateEnum
     */
    private StateEnum(String name, String stateEnum)
    {
        super(name, stateEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static StateEnum getEnum(String stateEnum)
    {
        return (StateEnum)getEnum(StateEnum.class, stateEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(StateEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(StateEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(StateEnum.class);
    }
}