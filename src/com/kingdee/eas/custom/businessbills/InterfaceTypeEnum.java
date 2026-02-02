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
public class InterfaceTypeEnum extends StringEnum
{
    public static final String BIZ_INTERFACE_VALUE = "1";//alias=业务接口
    public static final String DATA_INTERFACE_VALUE = "2";//alias=数据接口
    public static final String SYS_INTERFAC_VALUE = "3";//alias=同步接口

    public static final InterfaceTypeEnum BIZ_INTERFACE = new InterfaceTypeEnum("BIZ_INTERFACE", BIZ_INTERFACE_VALUE);
    public static final InterfaceTypeEnum DATA_INTERFACE = new InterfaceTypeEnum("DATA_INTERFACE", DATA_INTERFACE_VALUE);
    public static final InterfaceTypeEnum SYS_INTERFAC = new InterfaceTypeEnum("SYS_INTERFAC", SYS_INTERFAC_VALUE);

    /**
     * construct function
     * @param String interfaceTypeEnum
     */
    private InterfaceTypeEnum(String name, String interfaceTypeEnum)
    {
        super(name, interfaceTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static InterfaceTypeEnum getEnum(String interfaceTypeEnum)
    {
        return (InterfaceTypeEnum)getEnum(InterfaceTypeEnum.class, interfaceTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(InterfaceTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(InterfaceTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(InterfaceTypeEnum.class);
    }
}