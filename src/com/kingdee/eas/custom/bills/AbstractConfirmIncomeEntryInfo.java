package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractConfirmIncomeEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractConfirmIncomeEntryInfo()
    {
        this("id");
    }
    protected AbstractConfirmIncomeEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单据头 property 
     */
    public com.kingdee.eas.custom.bills.ConfirmIncomeInfo getParent()
    {
        return (com.kingdee.eas.custom.bills.ConfirmIncomeInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.bills.ConfirmIncomeInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:分录's 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.incomeType getIncomeType()
    {
        return com.kingdee.eas.custom.businessbills.incomeType.getEnum(getString("incomeType"));
    }
    public void setIncomeType(com.kingdee.eas.custom.businessbills.incomeType item)
    {
		if (item != null) {
        setString("incomeType", item.getValue());
		}
    }
    /**
     * Object:分录's 合计金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("36253150");
    }
}