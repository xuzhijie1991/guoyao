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
public class interestState extends StringEnum
{
    public static final String STOP_VALUE = "0";//alias=Í£Ï¢
    public static final String START_VALUE = "1";//alias=¼ÆÏ¢

    public static final interestState stop = new interestState("stop", STOP_VALUE);
    public static final interestState start = new interestState("start", START_VALUE);

    /**
     * construct function
     * @param String interestState
     */
    private interestState(String name, String interestState)
    {
        super(name, interestState);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static interestState getEnum(String interestState)
    {
        return (interestState)getEnum(interestState.class, interestState);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(interestState.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(interestState.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(interestState.class);
    }
}