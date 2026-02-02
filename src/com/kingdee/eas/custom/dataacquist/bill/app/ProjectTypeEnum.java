/**
 * output package name
 */
package com.kingdee.eas.custom.dataacquist.bill.app;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class ProjectTypeEnum extends StringEnum
{
    public static final String KBSB_VALUE = "01";//alias=开办设备
    public static final String KBXX_VALUE = "02";//alias=开办信息
    public static final String DXXM_VALUE = "03";//alias=大修项目
    public static final String SBXM_VALUE = "04";//alias=设备项目
    public static final String XXHXM_VALUE = "05";//alias=信息化项目
    public static final String QT_VALUE = "99";//alias=其他

    public static final ProjectTypeEnum KBSB = new ProjectTypeEnum("KBSB", KBSB_VALUE);
    public static final ProjectTypeEnum KBXX = new ProjectTypeEnum("KBXX", KBXX_VALUE);
    public static final ProjectTypeEnum DXXM = new ProjectTypeEnum("DXXM", DXXM_VALUE);
    public static final ProjectTypeEnum SBXM = new ProjectTypeEnum("SBXM", SBXM_VALUE);
    public static final ProjectTypeEnum XXHXM = new ProjectTypeEnum("XXHXM", XXHXM_VALUE);
    public static final ProjectTypeEnum QT = new ProjectTypeEnum("QT", QT_VALUE);

    /**
     * construct function
     * @param String projectTypeEnum
     */
    private ProjectTypeEnum(String name, String projectTypeEnum)
    {
        super(name, projectTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static ProjectTypeEnum getEnum(String projectTypeEnum)
    {
        return (ProjectTypeEnum)getEnum(ProjectTypeEnum.class, projectTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(ProjectTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(ProjectTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(ProjectTypeEnum.class);
    }
}