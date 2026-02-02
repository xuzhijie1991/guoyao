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
public class budgetLogRunTypeEnum extends StringEnum
{
    public static final String FACADERUN_VALUE = "0";//alias=事务执行
    public static final String REPORTRUN_VALUE = "1";//alias=报表执行
    public static final String OTHERRUN_VALUE = "2";//alias=其他执行

    public static final budgetLogRunTypeEnum FacadeRun = new budgetLogRunTypeEnum("FacadeRun", FACADERUN_VALUE);
    public static final budgetLogRunTypeEnum ReportRun = new budgetLogRunTypeEnum("ReportRun", REPORTRUN_VALUE);
    public static final budgetLogRunTypeEnum OtherRun = new budgetLogRunTypeEnum("OtherRun", OTHERRUN_VALUE);

    /**
     * construct function
     * @param String budgetLogRunTypeEnum
     */
    private budgetLogRunTypeEnum(String name, String budgetLogRunTypeEnum)
    {
        super(name, budgetLogRunTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static budgetLogRunTypeEnum getEnum(String budgetLogRunTypeEnum)
    {
        return (budgetLogRunTypeEnum)getEnum(budgetLogRunTypeEnum.class, budgetLogRunTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(budgetLogRunTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(budgetLogRunTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(budgetLogRunTypeEnum.class);
    }
}