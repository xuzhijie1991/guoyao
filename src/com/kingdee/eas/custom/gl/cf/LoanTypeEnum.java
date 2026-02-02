/**
 * output package name
 */
package com.kingdee.eas.custom.gl.cf;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class LoanTypeEnum extends StringEnum
{
    public static final String NULL_VALUE = "-1";//alias=
    public static final String LONGLOAD_VALUE = "0";//alias=长期借款
    public static final String SHORTLOAD_VALUE = "1";//alias=短期借款

    public static final LoanTypeEnum NULL = new LoanTypeEnum("NULL", NULL_VALUE);
    public static final LoanTypeEnum LONGLOAD = new LoanTypeEnum("LONGLOAD", LONGLOAD_VALUE);
    public static final LoanTypeEnum SHORTLOAD = new LoanTypeEnum("SHORTLOAD", SHORTLOAD_VALUE);

    /**
     * construct function
     * @param String loanTypeEnum
     */
    private LoanTypeEnum(String name, String loanTypeEnum)
    {
        super(name, loanTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static LoanTypeEnum getEnum(String loanTypeEnum)
    {
        return (LoanTypeEnum)getEnum(LoanTypeEnum.class, loanTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(LoanTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(LoanTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(LoanTypeEnum.class);
    }
}