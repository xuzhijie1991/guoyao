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
public class tenantStatus extends StringEnum
{
    public static final String SIGN_VALUE = "1";//alias=签约
    public static final String START_VALUE = "2";//alias=起租
    public static final String STOP_VALUE = "3";//alias=撤销
    public static final String END_VALUE = "4";//alias=结束
    public static final String PRESTART_VALUE = "5";//alias=预起租

    public static final tenantStatus sign = new tenantStatus("sign", SIGN_VALUE);
    public static final tenantStatus start = new tenantStatus("start", START_VALUE);
    public static final tenantStatus stop = new tenantStatus("stop", STOP_VALUE);
    public static final tenantStatus end = new tenantStatus("end", END_VALUE);
    public static final tenantStatus preStart = new tenantStatus("preStart", PRESTART_VALUE);

    /**
     * construct function
     * @param String tenantStatus
     */
    private tenantStatus(String name, String tenantStatus)
    {
        super(name, tenantStatus);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static tenantStatus getEnum(String tenantStatus)
    {
        return (tenantStatus)getEnum(tenantStatus.class, tenantStatus);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(tenantStatus.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(tenantStatus.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(tenantStatus.class);
    }
}