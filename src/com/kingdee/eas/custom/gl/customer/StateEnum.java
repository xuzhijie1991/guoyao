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
public class StateEnum extends StringEnum
{
    public static final String NOT_VALUE = "NOT";//alias=Î´Ö´ÐÐ
    public static final String SUCCEED_VALUE = "succeed";//alias=³É¹¦
    public static final String FAIL_VALUE = "fail";//alias=Ê§°Ü

    public static final StateEnum NOT = new StateEnum("NOT", NOT_VALUE);
    public static final StateEnum SUCCEED = new StateEnum("SUCCEED", SUCCEED_VALUE);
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