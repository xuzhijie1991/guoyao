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
public class ContractChangeTypeEnum extends StringEnum
{
    public static final String START_VALUE = "start";//alias=合同起租
    public static final String CHANGE_VALUE = "change";//alias=合同变更
    public static final String SPCHANGE_VALUE = "spChange";//alias=特殊变更
    public static final String INTERESTCHANGE_VALUE = "interestChange";//alias=调息变更
    public static final String TAXRATECHANGE_VALUE = "taxRateChange";//alias=税率变更
    public static final String RENTCHANGE_VALUE = "rentChange";//alias=租金变更
    public static final String REBATESHARE_VALUE = "rebateShare";//alias=返利分摊

    public static final ContractChangeTypeEnum start = new ContractChangeTypeEnum("start", START_VALUE);
    public static final ContractChangeTypeEnum change = new ContractChangeTypeEnum("change", CHANGE_VALUE);
    public static final ContractChangeTypeEnum spChange = new ContractChangeTypeEnum("spChange", SPCHANGE_VALUE);
    public static final ContractChangeTypeEnum interestChange = new ContractChangeTypeEnum("interestChange", INTERESTCHANGE_VALUE);
    public static final ContractChangeTypeEnum taxRateChange = new ContractChangeTypeEnum("taxRateChange", TAXRATECHANGE_VALUE);
    public static final ContractChangeTypeEnum rentChange = new ContractChangeTypeEnum("rentChange", RENTCHANGE_VALUE);
    public static final ContractChangeTypeEnum rebateShare = new ContractChangeTypeEnum("rebateShare", REBATESHARE_VALUE);

    /**
     * construct function
     * @param String contractChangeTypeEnum
     */
    private ContractChangeTypeEnum(String name, String contractChangeTypeEnum)
    {
        super(name, contractChangeTypeEnum);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static ContractChangeTypeEnum getEnum(String contractChangeTypeEnum)
    {
        return (ContractChangeTypeEnum)getEnum(ContractChangeTypeEnum.class, contractChangeTypeEnum);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(ContractChangeTypeEnum.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(ContractChangeTypeEnum.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(ContractChangeTypeEnum.class);
    }
}