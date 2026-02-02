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
public class IntefaceStatusEnum extends StringEnum
{
    public static final String START_VALUE = "2";//alias=开始
    public static final String READY_VALUE = "1";//alias=就绪
    public static final String WORKING_VALUE = "3";//alias=执行中
    public static final String END_VALUE = "4";//alias=结束
    public static final String SUCCEED_VALUE = "5";//alias=成功
    public static final String FAILD_VALUE = "6";//alias=失败

    public static final IntefaceStatusEnum START = new IntefaceStatusEnum("START", START_VALUE);
    public static final IntefaceStatusEnum READY = new IntefaceStatusEnum("READY", READY_VALUE);
    public static final IntefaceStatusEnum WORKING = new IntefaceStatusEnum("WORKING", WORKING_VALUE);
    public static final IntefaceStatusEnum END = new IntefaceStatusEnum("END", END_VALUE);
    public static final IntefaceStatusEnum SUCCEED = new IntefaceStatusEnum("SUCCEED", SUCCEED_VALUE);
    public static final IntefaceStatusEnum FAILD = new IntefaceStatusEnum("FAILD", FAILD_VALUE);

    /**
     * construct function
     * @param String intefaceStatusEnum
     */
    private IntefaceStatusEnum(String name, String intefaceStatusEnum)
    {
        super(name, intefaceStatusEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static IntefaceStatusEnum getEnum(String intefaceStatusEnum)
    {
        return (IntefaceStatusEnum)getEnum(IntefaceStatusEnum.class, intefaceStatusEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(IntefaceStatusEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(IntefaceStatusEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(IntefaceStatusEnum.class);
    }
}