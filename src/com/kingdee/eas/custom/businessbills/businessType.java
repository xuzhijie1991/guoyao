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
public class businessType extends StringEnum
{
    public static final String FACTORING_VALUE = "1";//alias=±£Àí
    public static final String COMMISSION_VALUE = "2";//alias=Î¯´û

    public static final businessType factoring = new businessType("factoring", FACTORING_VALUE);
    public static final businessType commission = new businessType("commission", COMMISSION_VALUE);

    /**
     * construct function
     * @param String businessType
     */
    private businessType(String name, String businessType)
    {
        super(name, businessType);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static businessType getEnum(String businessType)
    {
        return (businessType)getEnum(businessType.class, businessType);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(businessType.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(businessType.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(businessType.class);
    }
}