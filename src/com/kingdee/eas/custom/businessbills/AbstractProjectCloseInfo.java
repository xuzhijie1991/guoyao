package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractProjectCloseInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractProjectCloseInfo()
    {
        this("id");
    }
    protected AbstractProjectCloseInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:合同关闭's 是否生成凭证property 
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
     * Object:合同关闭's 合同号property 
     */
    public String getContractNumber()
    {
        return getString("contractNumber");
    }
    public void setContractNumber(String item)
    {
        setString("contractNumber", item);
    }
    /**
     * Object: 合同关闭 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getLessee()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("lessee");
    }
    public void setLessee(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("lessee", item);
    }
    /**
     * Object:合同关闭's 关闭日期property 
     */
    public java.util.Date getCloseDate()
    {
        return getDate("closeDate");
    }
    public void setCloseDate(java.util.Date item)
    {
        setDate("closeDate", item);
    }
    /**
     * Object:合同关闭's 合同金额property 
     */
    public java.math.BigDecimal getContractAmount()
    {
        return getBigDecimal("contractAmount");
    }
    public void setContractAmount(java.math.BigDecimal item)
    {
        setBigDecimal("contractAmount", item);
    }
    /**
     * Object:合同关闭's 租金总额property 
     */
    public java.math.BigDecimal getTotalRant()
    {
        return getBigDecimal("totalRant");
    }
    public void setTotalRant(java.math.BigDecimal item)
    {
        setBigDecimal("totalRant", item);
    }
    /**
     * Object:合同关闭's 手续费property 
     */
    public java.math.BigDecimal getServiceCharge()
    {
        return getBigDecimal("serviceCharge");
    }
    public void setServiceCharge(java.math.BigDecimal item)
    {
        setBigDecimal("serviceCharge", item);
    }
    /**
     * Object:合同关闭's 咨询费property 
     */
    public java.math.BigDecimal getConsulationFee()
    {
        return getBigDecimal("consulationFee");
    }
    public void setConsulationFee(java.math.BigDecimal item)
    {
        setBigDecimal("consulationFee", item);
    }
    /**
     * Object:合同关闭's 保险费property 
     */
    public java.math.BigDecimal getInsurancePremium()
    {
        return getBigDecimal("insurancePremium");
    }
    public void setInsurancePremium(java.math.BigDecimal item)
    {
        setBigDecimal("insurancePremium", item);
    }
    /**
     * Object:合同关闭's 首付款property 
     */
    public java.math.BigDecimal getFirstPayment()
    {
        return getBigDecimal("firstPayment");
    }
    public void setFirstPayment(java.math.BigDecimal item)
    {
        setBigDecimal("firstPayment", item);
    }
    /**
     * Object:合同关闭's 保证金property 
     */
    public java.math.BigDecimal getBond()
    {
        return getBigDecimal("bond");
    }
    public void setBond(java.math.BigDecimal item)
    {
        setBigDecimal("bond", item);
    }
    /**
     * Object:合同关闭's 起租日property 
     */
    public java.util.Date getRentalDay()
    {
        return getDate("rentalDay");
    }
    public void setRentalDay(java.util.Date item)
    {
        setDate("rentalDay", item);
    }
    /**
     * Object:合同关闭's 到期日property 
     */
    public java.util.Date getDueDate()
    {
        return getDate("dueDate");
    }
    public void setDueDate(java.util.Date item)
    {
        setDate("dueDate", item);
    }
    /**
     * Object:合同关闭's 预制凭证号property 
     */
    public String getPreVoucherNum()
    {
        return getString("preVoucherNum");
    }
    public void setPreVoucherNum(String item)
    {
        setString("preVoucherNum", item);
    }
    /**
     * Object:合同关闭's 正式凭证号property 
     */
    public String getOffVoucherNum()
    {
        return getString("offVoucherNum");
    }
    public void setOffVoucherNum(String item)
    {
        setString("offVoucherNum", item);
    }
    /**
     * Object:合同关闭's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("8A4D6B46");
    }
}