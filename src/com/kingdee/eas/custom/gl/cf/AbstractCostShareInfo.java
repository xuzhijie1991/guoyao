package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostShareInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractCostShareInfo()
    {
        this("id");
    }
    protected AbstractCostShareInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:费用分摊's 是否生成凭证property 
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
     * Object:费用分摊's 贷款合同编号property 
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
     * Object:费用分摊's 是否同业property 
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
     * Object:费用分摊's 是否质押property 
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
     * Object:费用分摊's 是否担保property 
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
     * Object: 费用分摊 's 资金合作方 property 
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
     * Object:费用分摊's 贷款起始日property 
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
     * Object:费用分摊's 贷款终止日property 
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
     * Object:费用分摊's 费用类型property 
     */
    public String getExpenseType()
    {
        return getString("expenseType");
    }
    public void setExpenseType(String item)
    {
        setString("expenseType", item);
    }
    /**
     * Object:费用分摊's 计划收付日期property 
     */
    public java.util.Date getPlanedRecDate()
    {
        return getDate("planedRecDate");
    }
    public void setPlanedRecDate(java.util.Date item)
    {
        setDate("planedRecDate", item);
    }
    /**
     * Object:费用分摊's 是否计提property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsAmort()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isAmort"));
    }
    public void setIsAmort(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isAmort", item.getValue());
		}
    }
    /**
     * Object:费用分摊's 实际支付日期property 
     */
    public java.util.Date getActPayDate()
    {
        return getDate("actPayDate");
    }
    public void setActPayDate(java.util.Date item)
    {
        setDate("actPayDate", item);
    }
    /**
     * Object:费用分摊's 实际支付金额property 
     */
    public java.math.BigDecimal getActPayAmount()
    {
        return getBigDecimal("actPayAmount");
    }
    public void setActPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("actPayAmount", item);
    }
    /**
     * Object:费用分摊's 总摊销期次property 
     */
    public int getAmortTotalCount()
    {
        return getInt("amortTotalCount");
    }
    public void setAmortTotalCount(int item)
    {
        setInt("amortTotalCount", item);
    }
    /**
     * Object:费用分摊's 已摊销期次property 
     */
    public int getAmortedCount()
    {
        return getInt("amortedCount");
    }
    public void setAmortedCount(int item)
    {
        setInt("amortedCount", item);
    }
    /**
     * Object:费用分摊's 剩余摊销期次property 
     */
    public int getAmortLeftCount()
    {
        return getInt("amortLeftCount");
    }
    public void setAmortLeftCount(int item)
    {
        setInt("amortLeftCount", item);
    }
    /**
     * Object:费用分摊's 摊销月份property 
     */
    public String getAmortMonth()
    {
        return getString("amortMonth");
    }
    public void setAmortMonth(String item)
    {
        setString("amortMonth", item);
    }
    /**
     * Object:费用分摊's 摊销金额property 
     */
    public java.math.BigDecimal getAmortAmount()
    {
        return getBigDecimal("amortAmount");
    }
    public void setAmortAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amortAmount", item);
    }
    /**
     * Object:费用分摊's 计划支付金额property 
     */
    public java.math.BigDecimal getPlanedPayAmount()
    {
        return getBigDecimal("planedPayAmount");
    }
    public void setPlanedPayAmount(java.math.BigDecimal item)
    {
        setBigDecimal("planedPayAmount", item);
    }
    /**
     * Object: 费用分摊 's 会计期间 property 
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
     * Object: 费用分摊 's 公司 property 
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
     * Object:费用分摊's 记账日期property 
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
     * Object:费用分摊's 借款类型property 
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
     * Object:费用分摊's 预制证错误信息property 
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
     * Object:费用分摊's 数据来源property 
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
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("C293410B");
    }
}