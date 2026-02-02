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
public class FilterRelationEnum extends StringEnum
{
    public static final String AND_VALUE = "1";//alias=гр
    public static final String OR_VALUE = "2";//alias=╩Р
    public static final String NULL_VALUE = "0";//alias= 

    public static final FilterRelationEnum AND = new FilterRelationEnum("AND", AND_VALUE);
    public static final FilterRelationEnum OR = new FilterRelationEnum("OR", OR_VALUE);
    public static final FilterRelationEnum NULL = new FilterRelationEnum("NULL", NULL_VALUE);

    /**
     * construct function
     * @param String filterRelationEnum
     */
    private FilterRelationEnum(String name, String filterRelationEnum)
    {
        super(name, filterRelationEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static FilterRelationEnum getEnum(String filterRelationEnum)
    {
        return (FilterRelationEnum)getEnum(FilterRelationEnum.class, filterRelationEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(FilterRelationEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(FilterRelationEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(FilterRelationEnum.class);
    }
}