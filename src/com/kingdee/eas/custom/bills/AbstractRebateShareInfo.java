package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRebateShareInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRebateShareInfo()
    {
        this("id");
    }
    protected AbstractRebateShareInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:返利分摊's 是否生成凭证property 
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
     * Object: 返利分摊 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    /**
     * Object:返利分摊's 起租日property 
     */
    public java.util.Date getStartDate()
    {
        return getDate("startDate");
    }
    public void setStartDate(java.util.Date item)
    {
        setDate("startDate", item);
    }
    /**
     * Object:返利分摊's 返利金额property 
     */
    public java.math.BigDecimal getRebateAmount()
    {
        return getBigDecimal("rebateAmount");
    }
    public void setRebateAmount(java.math.BigDecimal item)
    {
        setBigDecimal("rebateAmount", item);
    }
    /**
     * Object:返利分摊's 是否分摊property 
     */
    public boolean isIsNotShare()
    {
        return getBoolean("isNotShare");
    }
    public void setIsNotShare(boolean item)
    {
        setBoolean("isNotShare", item);
    }
    /**
     * Object:返利分摊's 已刷新凭证property 
     */
    public boolean isIsRefVoucher()
    {
        return getBoolean("isRefVoucher");
    }
    public void setIsRefVoucher(boolean item)
    {
        setBoolean("isRefVoucher", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("B1F55FF5");
    }
}