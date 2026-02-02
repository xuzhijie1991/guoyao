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
public class adjustRunStatus extends StringEnum
{
    public static final String UN_RUN_VALUE = "0";//alias=未处理
    public static final String SUCCESS_RUN_VALUE = "1";//alias=处理正常
    public static final String FAIL_RUN_VALUE = "2";//alias=处理异常

    public static final adjustRunStatus UN_RUN = new adjustRunStatus("UN_RUN", UN_RUN_VALUE);
    public static final adjustRunStatus SUCCESS_RUN = new adjustRunStatus("SUCCESS_RUN", SUCCESS_RUN_VALUE);
    public static final adjustRunStatus FAIL_RUN = new adjustRunStatus("FAIL_RUN", FAIL_RUN_VALUE);

    /**
     * construct function
     * @param String adjustRunStatus
     */
    private adjustRunStatus(String name, String adjustRunStatus)
    {
        super(name, adjustRunStatus);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static adjustRunStatus getEnum(String adjustRunStatus)
    {
        return (adjustRunStatus)getEnum(adjustRunStatus.class, adjustRunStatus);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(adjustRunStatus.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(adjustRunStatus.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(adjustRunStatus.class);
    }
}