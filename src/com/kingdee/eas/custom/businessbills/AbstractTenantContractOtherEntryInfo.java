package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTenantContractOtherEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractTenantContractOtherEntryInfo()
    {
        this("id");
    }
    protected AbstractTenantContractOtherEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 租金变更分录 's null property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:租金变更分录's 变更类型property 
     */
    public com.kingdee.eas.custom.businessbills.changeType getChangeType()
    {
        return com.kingdee.eas.custom.businessbills.changeType.getEnum(getString("changeType"));
    }
    public void setChangeType(com.kingdee.eas.custom.businessbills.changeType item)
    {
		if (item != null) {
        setString("changeType", item.getValue());
		}
    }
    /**
     * Object:租金变更分录's 租金日(后)property 
     */
    public java.util.Date getRentDateAfter()
    {
        return getDate("rentDateAfter");
    }
    public void setRentDateAfter(java.util.Date item)
    {
        setDate("rentDateAfter", item);
    }
    /**
     * Object:租金变更分录's 租金(后)property 
     */
    public java.math.BigDecimal getRentAfter()
    {
        return getBigDecimal("rentAfter");
    }
    public void setRentAfter(java.math.BigDecimal item)
    {
        setBigDecimal("rentAfter", item);
    }
    /**
     * Object:租金变更分录's 利息(后)property 
     */
    public java.math.BigDecimal getInterestAfter()
    {
        return getBigDecimal("interestAfter");
    }
    public void setInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("interestAfter", item);
    }
    /**
     * Object:租金变更分录's 本金(后)property 
     */
    public java.math.BigDecimal getPrincipalAfter()
    {
        return getBigDecimal("principalAfter");
    }
    public void setPrincipalAfter(java.math.BigDecimal item)
    {
        setBigDecimal("principalAfter", item);
    }
    /**
     * Object:租金变更分录's 租金日(前)property 
     */
    public java.util.Date getRentDateBefore()
    {
        return getDate("rentDateBefore");
    }
    public void setRentDateBefore(java.util.Date item)
    {
        setDate("rentDateBefore", item);
    }
    /**
     * Object:租金变更分录's 租金(前)property 
     */
    public java.math.BigDecimal getRentBefore()
    {
        return getBigDecimal("rentBefore");
    }
    public void setRentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("rentBefore", item);
    }
    /**
     * Object:租金变更分录's 本金(前)property 
     */
    public java.math.BigDecimal getPrincipalBefore()
    {
        return getBigDecimal("principalBefore");
    }
    public void setPrincipalBefore(java.math.BigDecimal item)
    {
        setBigDecimal("principalBefore", item);
    }
    /**
     * Object:租金变更分录's 利息(前)property 
     */
    public java.math.BigDecimal getInterestBefore()
    {
        return getBigDecimal("interestBefore");
    }
    public void setInterestBefore(java.math.BigDecimal item)
    {
        setBigDecimal("interestBefore", item);
    }
    /**
     * Object:租金变更分录's 期次（前）property 
     */
    public String getIssueBefore()
    {
        return getString("issueBefore");
    }
    public void setIssueBefore(String item)
    {
        setString("issueBefore", item);
    }
    /**
     * Object:租金变更分录's 期次（后）property 
     */
    public String getIssueAfter()
    {
        return getString("issueAfter");
    }
    public void setIssueAfter(String item)
    {
        setString("issueAfter", item);
    }
    /**
     * Object:租金变更分录's 变更时间property 
     */
    public java.util.Date getChangeDate()
    {
        return getDate("changeDate");
    }
    public void setChangeDate(java.util.Date item)
    {
        setDate("changeDate", item);
    }
    /**
     * Object:租金变更分录's 变更类型property 
     */
    public String getChangeTypeStr()
    {
        return getString("changeTypeStr");
    }
    public void setChangeTypeStr(String item)
    {
        setString("changeTypeStr", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("7C95EEA5");
    }
}