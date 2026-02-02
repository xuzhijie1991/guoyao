/**
 * output package name
 */
package com.kingdee.eas.custom.gl.bizupdate.bills.app;

import java.util.Map;
import java.util.List;
import java.util.Iterator;
import com.kingdee.util.enums.StringEnum;

/**
 * output class name
 */
public class BizWFStateEnum extends StringEnum
{
    public static final String ADDNEW_VALUE = "0";//alias=新建
    public static final String CONSUME_VALUE = "10";//alias=等待回调
    public static final String END_VALUE = "20";//alias=结束

    public static final BizWFStateEnum ADDNEW = new BizWFStateEnum("ADDNEW", ADDNEW_VALUE);
    public static final BizWFStateEnum CONSUME = new BizWFStateEnum("CONSUME", CONSUME_VALUE);
    public static final BizWFStateEnum END = new BizWFStateEnum("END", END_VALUE);

    /**
     * construct function
     * @param String bizWFStateEnum
     */
    private BizWFStateEnum(String name, String bizWFStateEnum)
    {
        super(name, bizWFStateEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static BizWFStateEnum getEnum(String bizWFStateEnum)
    {
        return (BizWFStateEnum)getEnum(BizWFStateEnum.class, bizWFStateEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(BizWFStateEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(BizWFStateEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(BizWFStateEnum.class);
    }
}