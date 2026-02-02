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
public class interfaceType extends StringEnum
{
    public static final String CONTRACTBASE_VALUE = "contractBase";//alias=合同信息同步
    public static final String RENTBILL_VALUE = "rentBill";//alias=租金核销
    public static final String FUNDBILL_VALUE = "fundBill";//alias=资金核销
    public static final String PREBILL_VALUE = "preBill";//alias=预收核销
    public static final String PAYCONFIRM_VALUE = "payConfirm";//alias=投放审批
    public static final String CLOSEACCOUNT_VALUE = "closeAccount";//alias=关账
    public static final String INTERESTRATECHANGE_VALUE = "interestRateChange";//alias=调息
    public static final String MARGINDEDUCTION_VALUE = "marginDeduction";//alias=保证金抵扣
    public static final String PUTPAYMENT_VALUE = "putPayment";//alias=资金投放
    public static final String CONTRACTSTATE_VALUE = "contractState";//alias=合同撤销
    public static final String OTHER_VALUE = "other";//alias=其他
    public static final String UNEXECUTED_VALUE = "unexecuted";//alias=未执行

    public static final interfaceType contractBase = new interfaceType("contractBase", CONTRACTBASE_VALUE);
    public static final interfaceType rentBill = new interfaceType("rentBill", RENTBILL_VALUE);
    public static final interfaceType fundBill = new interfaceType("fundBill", FUNDBILL_VALUE);
    public static final interfaceType preBill = new interfaceType("preBill", PREBILL_VALUE);
    public static final interfaceType payConfirm = new interfaceType("payConfirm", PAYCONFIRM_VALUE);
    public static final interfaceType closeAccount = new interfaceType("closeAccount", CLOSEACCOUNT_VALUE);
    public static final interfaceType interestRateChange = new interfaceType("interestRateChange", INTERESTRATECHANGE_VALUE);
    public static final interfaceType marginDeduction = new interfaceType("marginDeduction", MARGINDEDUCTION_VALUE);
    public static final interfaceType putPayment = new interfaceType("putPayment", PUTPAYMENT_VALUE);
    public static final interfaceType contractState = new interfaceType("contractState", CONTRACTSTATE_VALUE);
    public static final interfaceType other = new interfaceType("other", OTHER_VALUE);
    public static final interfaceType unexecuted = new interfaceType("unexecuted", UNEXECUTED_VALUE);

    /**
     * construct function
     * @param String interfaceType
     */
    private interfaceType(String name, String interfaceType)
    {
        super(name, interfaceType);
    }
    
    /**
     * getEnum function
     * @param String arguments
     */
    public static interfaceType getEnum(String interfaceType)
    {
        return (interfaceType)getEnum(interfaceType.class, interfaceType);
    }

    /**
     * getEnumMap function
     */
    public static Map getEnumMap()
    {
        return getEnumMap(interfaceType.class);
    }

    /**
     * getEnumList function
     */
    public static List getEnumList()
    {
         return getEnumList(interfaceType.class);
    }
    
    /**
     * getIterator function
     */
    public static Iterator iterator()
    {
         return iterator(interfaceType.class);
    }
}