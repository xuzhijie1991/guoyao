package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractChangeManageAssEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractChangeManageAssEntryInfo()
    {
        this("id");
    }
    protected AbstractChangeManageAssEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 资金计划变更分录 's null property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.ChangeManageInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 资金计划变更分录 's 款项类型（前） property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostTypeBefore()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costTypeBefore");
    }
    public void setCostTypeBefore(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costTypeBefore", item);
    }
    /**
     * Object:资金计划变更分录's 收付方向（前）property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayWayBefore()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payWayBefore"));
    }
    public void setPayWayBefore(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payWayBefore", item.getValue());
		}
    }
    /**
     * Object: 资金计划变更分录 's 收付对象（前） property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObjectBefore()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObjectBefore");
    }
    public void setRevObjectBefore(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObjectBefore", item);
    }
    /**
     * Object:资金计划变更分录's 计划日期（前）property 
     */
    public java.util.Date getPlanDateBefore()
    {
        return getDate("planDateBefore");
    }
    public void setPlanDateBefore(java.util.Date item)
    {
        setDate("planDateBefore", item);
    }
    /**
     * Object:资金计划变更分录's 税率（前）property 
     */
    public java.math.BigDecimal getTaxRateBefore()
    {
        return getBigDecimal("taxRateBefore");
    }
    public void setTaxRateBefore(java.math.BigDecimal item)
    {
        setBigDecimal("taxRateBefore", item);
    }
    /**
     * Object:资金计划变更分录's 金额（前）property 
     */
    public java.math.BigDecimal getAmountBefore()
    {
        return getBigDecimal("amountBefore");
    }
    public void setAmountBefore(java.math.BigDecimal item)
    {
        setBigDecimal("amountBefore", item);
    }
    /**
     * Object:资金计划变更分录's 收款金额property 
     */
    public java.math.BigDecimal getRevAmount()
    {
        return getBigDecimal("revAmount");
    }
    public void setRevAmount(java.math.BigDecimal item)
    {
        setBigDecimal("revAmount", item);
    }
    /**
     * Object: 资金计划变更分录 's 款项类型（后） property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostTypeAfter()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costTypeAfter");
    }
    public void setCostTypeAfter(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costTypeAfter", item);
    }
    /**
     * Object:资金计划变更分录's 收付方向（后）property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayWayAfter()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payWayAfter"));
    }
    public void setPayWayAfter(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payWayAfter", item.getValue());
		}
    }
    /**
     * Object: 资金计划变更分录 's 收付对象（后） property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getRevObjectAfter()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("revObjectAfter");
    }
    public void setRevObjectAfter(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("revObjectAfter", item);
    }
    /**
     * Object:资金计划变更分录's 收付日期（后）property 
     */
    public java.util.Date getPlanDateAfter()
    {
        return getDate("planDateAfter");
    }
    public void setPlanDateAfter(java.util.Date item)
    {
        setDate("planDateAfter", item);
    }
    /**
     * Object:资金计划变更分录's 税率（后）property 
     */
    public java.math.BigDecimal getTaxRateAfter()
    {
        return getBigDecimal("taxRateAfter");
    }
    public void setTaxRateAfter(java.math.BigDecimal item)
    {
        setBigDecimal("taxRateAfter", item);
    }
    /**
     * Object:资金计划变更分录's 金额（后）property 
     */
    public java.math.BigDecimal getAmountAfter()
    {
        return getBigDecimal("amountAfter");
    }
    public void setAmountAfter(java.math.BigDecimal item)
    {
        setBigDecimal("amountAfter", item);
    }
    /**
     * Object:资金计划变更分录's eleasing计划ID（前）property 
     */
    public String getPlanIdBefore()
    {
        return getString("planIdBefore");
    }
    public void setPlanIdBefore(String item)
    {
        setString("planIdBefore", item);
    }
    /**
     * Object:资金计划变更分录's eleasing计划ID（后）property 
     */
    public String getPlanIdAfter()
    {
        return getString("planIdAfter");
    }
    public void setPlanIdAfter(String item)
    {
        setString("planIdAfter", item);
    }
    /**
     * Object: 资金计划变更分录 's 税率（后-禁用） property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getTaxRateInfoAfter()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("taxRateInfoAfter");
    }
    public void setTaxRateInfoAfter(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("taxRateInfoAfter", item);
    }
    /**
     * Object: 资金计划变更分录 's 税率（前-禁用） property 
     */
    public com.kingdee.eas.custom.bills.TaxRateInfo getTaxRateInfoBefore()
    {
        return (com.kingdee.eas.custom.bills.TaxRateInfo)get("taxRateInfoBefore");
    }
    public void setTaxRateInfoBefore(com.kingdee.eas.custom.bills.TaxRateInfo item)
    {
        put("taxRateInfoBefore", item);
    }
    /**
     * Object:资金计划变更分录's 资金计划ID（前）property 
     */
    public String getAppIdBefore()
    {
        return getString("appIdBefore");
    }
    public void setAppIdBefore(String item)
    {
        setString("appIdBefore", item);
    }
    /**
     * Object:资金计划变更分录's 资金计划ID（后）property 
     */
    public String getAppIdAfter()
    {
        return getString("appIdAfter");
    }
    public void setAppIdAfter(String item)
    {
        setString("appIdAfter", item);
    }
    /**
     * Object:资金计划变更分录's superId（后）property 
     */
    public String getSuperIdAfter()
    {
        return getString("superIdAfter");
    }
    public void setSuperIdAfter(String item)
    {
        setString("superIdAfter", item);
    }
    /**
     * Object:资金计划变更分录's superId（前）property 
     */
    public String getSuperIdBefore()
    {
        return getString("superIdBefore");
    }
    public void setSuperIdBefore(String item)
    {
        setString("superIdBefore", item);
    }
    /**
     * Object:资金计划变更分录's 期初/期末（前）property 
     */
    public com.kingdee.eas.custom.businessbills.beforeOrAfterEnum getBeginEndBefore()
    {
        return com.kingdee.eas.custom.businessbills.beforeOrAfterEnum.getEnum(getString("beginEndBefore"));
    }
    public void setBeginEndBefore(com.kingdee.eas.custom.businessbills.beforeOrAfterEnum item)
    {
		if (item != null) {
        setString("beginEndBefore", item.getValue());
		}
    }
    /**
     * Object:资金计划变更分录's 期初/期末（后）property 
     */
    public com.kingdee.eas.custom.businessbills.beforeOrAfterEnum getBeginEndAfter()
    {
        return com.kingdee.eas.custom.businessbills.beforeOrAfterEnum.getEnum(getString("beginEndAfter"));
    }
    public void setBeginEndAfter(com.kingdee.eas.custom.businessbills.beforeOrAfterEnum item)
    {
		if (item != null) {
        setString("beginEndAfter", item.getValue());
		}
    }
    /**
     * Object:资金计划变更分录's 抵扣金额property 
     */
    public java.math.BigDecimal getMarginAmount()
    {
        return getBigDecimal("marginAmount");
    }
    public void setMarginAmount(java.math.BigDecimal item)
    {
        setBigDecimal("marginAmount", item);
    }
    /**
     * Object:资金计划变更分录's 坐扣金额property 
     */
    public java.math.BigDecimal getPutPayAmount()
    {
        return getBigDecimal("putPayAmount");
    }
    public void setPutPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("putPayAmount", item);
    }
    /**
     * Object:资金计划变更分录's 实收日期property 
     */
    public java.util.Date getRevDate()
    {
        return getDate("revDate");
    }
    public void setRevDate(java.util.Date item)
    {
        setDate("revDate", item);
    }
    /**
     * Object:资金计划变更分录's 是否预收property 
     */
    public boolean isIsPre()
    {
        return getBoolean("isPre");
    }
    public void setIsPre(boolean item)
    {
        setBoolean("isPre", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2DE868AD");
    }
}