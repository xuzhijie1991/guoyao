package com.kingdee.eas.custom.businessbills.lpr;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDetialLPREntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractDetialLPREntryInfo()
    {
        this("id");
    }
    protected AbstractDetialLPREntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金信息 's null property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:租金信息's 期次property 
     */
    public int getPeriod()
    {
        return getInt("period");
    }
    public void setPeriod(int item)
    {
        setInt("period", item);
    }
    /**
     * Object:租金信息's 调整前利息property 
     */
    public java.math.BigDecimal getBeforeInterest()
    {
        return getBigDecimal("beforeInterest");
    }
    public void setBeforeInterest(java.math.BigDecimal item)
    {
        setBigDecimal("beforeInterest", item);
    }
    /**
     * Object:租金信息's 调整后利息property 
     */
    public java.math.BigDecimal getAfterInterest()
    {
        return getBigDecimal("afterInterest");
    }
    public void setAfterInterest(java.math.BigDecimal item)
    {
        setBigDecimal("afterInterest", item);
    }
    /**
     * Object:租金信息's 调整前租金property 
     */
    public java.math.BigDecimal getBeforeRent()
    {
        return getBigDecimal("beforeRent");
    }
    public void setBeforeRent(java.math.BigDecimal item)
    {
        setBigDecimal("beforeRent", item);
    }
    /**
     * Object:租金信息's 调整后租金property 
     */
    public java.math.BigDecimal getAfterRent()
    {
        return getBigDecimal("afterRent");
    }
    public void setAfterRent(java.math.BigDecimal item)
    {
        setBigDecimal("afterRent", item);
    }
    /**
     * Object:租金信息's 调整状态property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum getAdjustStatus()
    {
        return com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum.getEnum(getString("adjustStatus"));
    }
    public void setAdjustStatus(com.kingdee.eas.custom.businessbills.lpr.AdjustStatusEnum item)
    {
		if (item != null) {
        setString("adjustStatus", item.getValue());
		}
    }
    /**
     * Object:租金信息's 备注property 
     */
    public String getDescription()
    {
        return getString("description");
    }
    public void setDescription(String item)
    {
        setString("description", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("66F286CC");
    }
}