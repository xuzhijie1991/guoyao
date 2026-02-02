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
public class incomeType extends StringEnum
{
    public static final String CONSULTINGFEES_VALUE = "0";//alias=咨询费收入
    public static final String POUNDAGE_VALUE = "1";//alias=手续费收入
    public static final String INTERESTINCOME_VALUE = "2";//alias=利息收入
    public static final String CLEAR_VALUE = "3";//alias=

    public static final incomeType CONSULTINGFEES = new incomeType("CONSULTINGFEES", CONSULTINGFEES_VALUE);
    public static final incomeType POUNDAGE = new incomeType("POUNDAGE", POUNDAGE_VALUE);
    public static final incomeType INTERESTINCOME = new incomeType("INTERESTINCOME", INTERESTINCOME_VALUE);
    public static final incomeType CLEAR = new incomeType("CLEAR", CLEAR_VALUE);

    /**
     * construct function
     * @param String incomeType
     */
    private incomeType(String name, String incomeType)
    {
        super(name, incomeType);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static incomeType getEnum(String incomeType)
    {
        return (incomeType)getEnum(incomeType.class, incomeType);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(incomeType.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(incomeType.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(incomeType.class);
    }
}