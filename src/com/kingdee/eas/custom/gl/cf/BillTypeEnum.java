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
public class BillTypeEnum extends StringEnum
{
    public static final String NULL_VALUE = "0";//alias= 
    public static final String SINGLEBANKAPPLY_VALUE = "10";//alias=单体银行提款申请
    public static final String SINGLEBANKCHANGE_VALUE = "15";//alias=单体银行提款变更
    public static final String TEAMBANKAPPLY_VALUE = "20";//alias=银团提款申请
    public static final String REPAYCAPITALANDINTEREST_VALUE = "30";//alias=还本付息
    public static final String QUOTALIMIT_VALUE = "40";//alias=扣额表
    public static final String PAYMENTCAP_VALUE = "50";//alias=费用付款_资金
    public static final String PAYMENTFIN_VALUE = "60";//alias=费用付款_财务
    public static final String PAYMENTRF_VALUE = "70";//alias=费用付款_红冲
    public static final String ACCRUEDINTEREST_VALUE = "80";//alias=应计会计利息
    public static final String COSTSHARE_VALUE = "90";//alias=费用分摊
    public static final String OTHER_VALUE = "99";//alias=其他

    public static final BillTypeEnum NULL = new BillTypeEnum("NULL", NULL_VALUE);
    public static final BillTypeEnum SINGLEBANKAPPLY = new BillTypeEnum("SINGLEBANKAPPLY", SINGLEBANKAPPLY_VALUE);
    public static final BillTypeEnum SINGLEBANKCHANGE = new BillTypeEnum("SINGLEBANKCHANGE", SINGLEBANKCHANGE_VALUE);
    public static final BillTypeEnum TEAMBANKAPPLY = new BillTypeEnum("TEAMBANKAPPLY", TEAMBANKAPPLY_VALUE);
    public static final BillTypeEnum REPAYCAPITALANDINTEREST = new BillTypeEnum("REPAYCAPITALANDINTEREST", REPAYCAPITALANDINTEREST_VALUE);
    public static final BillTypeEnum QUOTALIMIT = new BillTypeEnum("QUOTALIMIT", QUOTALIMIT_VALUE);
    public static final BillTypeEnum PAYMENTCAP = new BillTypeEnum("PAYMENTCAP", PAYMENTCAP_VALUE);
    public static final BillTypeEnum PAYMENTFIN = new BillTypeEnum("PAYMENTFIN", PAYMENTFIN_VALUE);
    public static final BillTypeEnum PAYMENTRF = new BillTypeEnum("PAYMENTRF", PAYMENTRF_VALUE);
    public static final BillTypeEnum ACCRUEDINTEREST = new BillTypeEnum("ACCRUEDINTEREST", ACCRUEDINTEREST_VALUE);
    public static final BillTypeEnum COSTSHARE = new BillTypeEnum("COSTSHARE", COSTSHARE_VALUE);
    public static final BillTypeEnum OTHER = new BillTypeEnum("OTHER", OTHER_VALUE);

    /**
     * construct function
     * @param String billTypeEnum
     */
    private BillTypeEnum(String name, String billTypeEnum)
    {
        super(name, billTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static BillTypeEnum getEnum(String billTypeEnum)
    {
        return (BillTypeEnum)getEnum(BillTypeEnum.class, billTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(BillTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(BillTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(BillTypeEnum.class);
    }
}