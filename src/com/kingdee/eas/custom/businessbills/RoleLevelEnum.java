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
public class RoleLevelEnum extends StringEnum
{
    public static final String READ_VALUE = "1";//alias=Ö»¶Á
    public static final String DONE_VALUE = "2";//alias=¿É²Ù×÷

    public static final RoleLevelEnum READ = new RoleLevelEnum("READ", READ_VALUE);
    public static final RoleLevelEnum DONE = new RoleLevelEnum("DONE", DONE_VALUE);

    /**
     * construct function
     * @param String roleLevelEnum
     */
    private RoleLevelEnum(String name, String roleLevelEnum)
    {
        super(name, roleLevelEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static RoleLevelEnum getEnum(String roleLevelEnum)
    {
        return (RoleLevelEnum)getEnum(RoleLevelEnum.class, roleLevelEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(RoleLevelEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(RoleLevelEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(RoleLevelEnum.class);
    }
}