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
public class changeType extends StringEnum
{
    public static final String TAXRATE_VALUE = "1";//alias=税率变更

    public static final changeType taxRate = new changeType("taxRate", TAXRATE_VALUE);

    /**
     * construct function
     * @param String changeType
     */
    private changeType(String name, String changeType)
    {
        super(name, changeType);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static changeType getEnum(String changeType)
    {
        return (changeType)getEnum(changeType.class, changeType);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(changeType.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(changeType.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(changeType.class);
    }
}