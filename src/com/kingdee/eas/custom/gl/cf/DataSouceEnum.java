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
public class DataSouceEnum extends StringEnum
{
    public static final String NULL_VALUE = "0";//alias=
    public static final String INTERFACE_VALUE = "10";//alias=外部接口
    public static final String MANUAL_VALUE = "20";//alias=手工单据

    public static final DataSouceEnum NULL = new DataSouceEnum("NULL", NULL_VALUE);
    public static final DataSouceEnum INTERFACE = new DataSouceEnum("INTERFACE", INTERFACE_VALUE);
    public static final DataSouceEnum MANUAL = new DataSouceEnum("MANUAL", MANUAL_VALUE);

    /**
     * construct function
     * @param String dataSouceEnum
     */
    private DataSouceEnum(String name, String dataSouceEnum)
    {
        super(name, dataSouceEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static DataSouceEnum getEnum(String dataSouceEnum)
    {
        return (DataSouceEnum)getEnum(DataSouceEnum.class, dataSouceEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(DataSouceEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(DataSouceEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(DataSouceEnum.class);
    }
}