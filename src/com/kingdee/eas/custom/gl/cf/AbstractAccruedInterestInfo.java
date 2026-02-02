package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAccruedInterestInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractAccruedInterestInfo()
    {
        this("id");
    }
    protected AbstractAccruedInterestInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:应计会计利息's 是否生成凭证property 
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
     * Object:应计会计利息's 贷款合同编号property 
     */
    public String getContractNum()
    {
        return getString("contractNum");
    }
    public void setContractNum(String item)
    {
        setString("contractNum", item);
    }
    /**
     * Object:应计会计利息's 是否同业property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsSameIndustry()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isSameIndustry"));
    }
    public void setIsSameIndustry(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isSameIndustry", item.getValue());
		}
    }
    /**
     * Object:应计会计利息's 是否质押property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsPledge()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isPledge"));
    }
    public void setIsPledge(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isPledge", item.getValue());
		}
    }
    /**
     * Object:应计会计利息's 是否担保property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsBail()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isBail"));
    }
    public void setIsBail(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isBail", item.getValue());
		}
    }
    /**
     * Object:应计会计利息's 计息月份property 
     */
    public String getMonth()
    {
        return getString("month");
    }
    public void setMonth(String item)
    {
        setString("month", item);
    }
    /**
     * Object: 应计会计利息 's 提款银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBank()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bank");
    }
    public void setBank(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bank", item);
    }
    /**
     * Object: 应计会计利息 's 币种 property 
     */
    public com.kingdee.eas.basedata.assistant.CurrencyInfo getCurrency()
    {
        return (com.kingdee.eas.basedata.assistant.CurrencyInfo)get("currency");
    }
    public void setCurrency(com.kingdee.eas.basedata.assistant.CurrencyInfo item)
    {
        put("currency", item);
    }
    /**
     * Object:应计会计利息's 贷款利率property 
     */
    public java.math.BigDecimal getLendingRate()
    {
        return getBigDecimal("lendingRate");
    }
    public void setLendingRate(java.math.BigDecimal item)
    {
        setBigDecimal("lendingRate", item);
    }
    /**
     * Object:应计会计利息's 剩余本金property 
     */
    public java.math.BigDecimal getLeftCapital()
    {
        return getBigDecimal("leftCapital");
    }
    public void setLeftCapital(java.math.BigDecimal item)
    {
        setBigDecimal("leftCapital", item);
    }
    /**
     * Object:应计会计利息's 计息起始日property 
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
     * Object:应计会计利息's 计息截止日property 
     */
    public java.util.Date getEndDate()
    {
        return getDate("endDate");
    }
    public void setEndDate(java.util.Date item)
    {
        setDate("endDate", item);
    }
    /**
     * Object:应计会计利息's 计息天数property 
     */
    public java.math.BigDecimal getDays()
    {
        return getBigDecimal("days");
    }
    public void setDays(java.math.BigDecimal item)
    {
        setBigDecimal("days", item);
    }
    /**
     * Object:应计会计利息's 计息利率property 
     */
    public java.math.BigDecimal getRate()
    {
        return getBigDecimal("rate");
    }
    public void setRate(java.math.BigDecimal item)
    {
        setBigDecimal("rate", item);
    }
    /**
     * Object:应计会计利息's 分段会计利息property 
     */
    public java.math.BigDecimal getSectionRate()
    {
        return getBigDecimal("sectionRate");
    }
    public void setSectionRate(java.math.BigDecimal item)
    {
        setBigDecimal("sectionRate", item);
    }
    /**
     * Object:应计会计利息's 分段成本property 
     */
    public java.math.BigDecimal getSectionCapital()
    {
        return getBigDecimal("sectionCapital");
    }
    public void setSectionCapital(java.math.BigDecimal item)
    {
        setBigDecimal("sectionCapital", item);
    }
    /**
     * Object:应计会计利息's 分段税额property 
     */
    public java.math.BigDecimal getSectionTax()
    {
        return getBigDecimal("sectionTax");
    }
    public void setSectionTax(java.math.BigDecimal item)
    {
        setBigDecimal("sectionTax", item);
    }
    /**
     * Object:应计会计利息's 应计会计利息调整property 
     */
    public java.math.BigDecimal getRateAdjust()
    {
        return getBigDecimal("rateAdjust");
    }
    public void setRateAdjust(java.math.BigDecimal item)
    {
        setBigDecimal("rateAdjust", item);
    }
    /**
     * Object:应计会计利息's 成本调整property 
     */
    public java.math.BigDecimal getCapitalAdjust()
    {
        return getBigDecimal("capitalAdjust");
    }
    public void setCapitalAdjust(java.math.BigDecimal item)
    {
        setBigDecimal("capitalAdjust", item);
    }
    /**
     * Object:应计会计利息's 税额调整property 
     */
    public java.math.BigDecimal getTaxAdjust()
    {
        return getBigDecimal("taxAdjust");
    }
    public void setTaxAdjust(java.math.BigDecimal item)
    {
        setBigDecimal("taxAdjust", item);
    }
    /**
     * Object:应计会计利息's 是否计提property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsAccrue()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isAccrue"));
    }
    public void setIsAccrue(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isAccrue", item.getValue());
		}
    }
    /**
     * Object: 应计会计利息 's 会计期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("period");
    }
    public void setPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("period", item);
    }
    /**
     * Object: 应计会计利息 's 公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object:应计会计利息's 记账日期property 
     */
    public java.util.Date getPeriodDate()
    {
        return getDate("periodDate");
    }
    public void setPeriodDate(java.util.Date item)
    {
        setDate("periodDate", item);
    }
    /**
     * Object:应计会计利息's 借款类型property 
     */
    public com.kingdee.eas.custom.gl.cf.LoanTypeEnum getLoanType()
    {
        return com.kingdee.eas.custom.gl.cf.LoanTypeEnum.getEnum(getString("loanType"));
    }
    public void setLoanType(com.kingdee.eas.custom.gl.cf.LoanTypeEnum item)
    {
		if (item != null) {
        setString("loanType", item.getValue());
		}
    }
    /**
     * Object:应计会计利息's 预制证错误信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    /**
     * Object:应计会计利息's 数据来源property 
     */
    public com.kingdee.eas.custom.gl.cf.DataSouceEnum getDataSouce()
    {
        return com.kingdee.eas.custom.gl.cf.DataSouceEnum.getEnum(getString("dataSouce"));
    }
    public void setDataSouce(com.kingdee.eas.custom.gl.cf.DataSouceEnum item)
    {
		if (item != null) {
        setString("dataSouce", item.getValue());
		}
    }
    /**
     * Object:应计会计利息's 贷款期限property 
     */
    public java.math.BigDecimal getLendingLimit()
    {
        return getBigDecimal("lendingLimit");
    }
    public void setLendingLimit(java.math.BigDecimal item)
    {
        setBigDecimal("lendingLimit", item);
    }
    /**
     * Object:应计会计利息's 借款品种property 
     */
    public String getLoanKind()
    {
        return getString("loanKind");
    }
    public void setLoanKind(String item)
    {
        setString("loanKind", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("6CA278A6");
    }
}