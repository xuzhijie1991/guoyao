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
public class ModelTemEnum extends StringEnum
{
    public static final String MK_VALUE = "1";//alias=Ä£¿é

    public static final ModelTemEnum MK = new ModelTemEnum("MK", MK_VALUE);

    /**
     * construct function
     * @param String modelTemEnum
     */
    private ModelTemEnum(String name, String modelTemEnum)
    {
        super(name, modelTemEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static ModelTemEnum getEnum(String modelTemEnum)
    {
        return (ModelTemEnum)getEnum(ModelTemEnum.class, modelTemEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(ModelTemEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(ModelTemEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(ModelTemEnum.class);
    }
}