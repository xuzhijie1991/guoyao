package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractBillInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractContractBillInfo()
    {
        this("id");
    }
    protected AbstractContractBillInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:合同开票's 是否生成凭证property 
     */
    public boolean isFivouchered()
    {
        return getBoolean("Fivouchered");
    }
    public void setFivouchered(boolean item)
    {
        setBoolean("Fivouchered", item);
    }
    /**
     * Object:合同开票's 费用类型property 
     */
    public com.kingdee.eas.custom.businessbills.PaymentTypeEnum getCostType()
    {
        return com.kingdee.eas.custom.businessbills.PaymentTypeEnum.getEnum(getString("costType"));
    }
    public void setCostType(com.kingdee.eas.custom.businessbills.PaymentTypeEnum item)
    {
		if (item != null) {
        setString("costType", item.getValue());
		}
    }
    /**
     * Object:合同开票's 金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    /**
     * Object:合同开票's 期次property 
     */
    public String getIssue()
    {
        return getString("issue");
    }
    public void setIssue(String item)
    {
        setString("issue", item);
    }
    /**
     * Object:合同开票's 收款日期property 
     */
    public java.util.Date getRecDate()
    {
        return getDate("recDate");
    }
    public void setRecDate(java.util.Date item)
    {
        setDate("recDate", item);
    }
    /**
     * Object:合同开票's 开票申请日期property 
     */
    public java.util.Date getInvAppDate()
    {
        return getDate("invAppDate");
    }
    public void setInvAppDate(java.util.Date item)
    {
        setDate("invAppDate", item);
    }
    /**
     * Object: 合同开票 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("D74F9960");
    }
}