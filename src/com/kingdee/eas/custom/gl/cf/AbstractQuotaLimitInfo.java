package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractQuotaLimitInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractQuotaLimitInfo()
    {
        this("id");
    }
    protected AbstractQuotaLimitInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:扣额表's 是否生成凭证property 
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
     * Object:扣额表's 贷款合同编号property 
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
     * Object:扣额表's 是否同业property 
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
     * Object:扣额表's 是否质押property 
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
     * Object:扣额表's 是否担保property 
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
     * Object: 扣额表 's 资金合作方 property 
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
     * Object:扣额表's 计划还款日期property 
     */
    public java.util.Date getPlanedPayDate()
    {
        return getDate("planedPayDate");
    }
    public void setPlanedPayDate(java.util.Date item)
    {
        setDate("planedPayDate", item);
    }
    /**
     * Object: 扣额表 's 付息账户 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccountRI()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("accountRI");
    }
    public void setAccountRI(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("accountRI", item);
    }
    /**
     * Object: 扣额表 's 付息银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBankRI()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bankRI");
    }
    public void setBankRI(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bankRI", item);
    }
    /**
     * Object:扣额表's 实际还款日期property 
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
     * Object:扣额表's 实际付息金额(元)property 
     */
    public java.math.BigDecimal getActAmountRI()
    {
        return getBigDecimal("actAmountRI");
    }
    public void setActAmountRI(java.math.BigDecimal item)
    {
        setBigDecimal("actAmountRI", item);
    }
    /**
     * Object:扣额表's 应扣税额property 
     */
    public java.math.BigDecimal getTaxLimit()
    {
        return getBigDecimal("taxLimit");
    }
    public void setTaxLimit(java.math.BigDecimal item)
    {
        setBigDecimal("taxLimit", item);
    }
    /**
     * Object:扣额表's 税率(%)property 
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
     * Object:扣额表's 是否计提property 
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
     * Object:扣额表's 付息账号property 
     */
    public String getAccountNumRI()
    {
        return getString("accountNumRI");
    }
    public void setAccountNumRI(String item)
    {
        setString("accountNumRI", item);
    }
    /**
     * Object: 扣额表 's 会计期间 property 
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
     * Object: 扣额表 's 公司 property 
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
     * Object:扣额表's 记账日期property 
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
     * Object:扣额表's 借款类型property 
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
     * Object:扣额表's 预制证错误信息property 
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
     * Object:扣额表's 数据来源property 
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
     * Object:扣额表's 付息银行property 
     */
    public String getBankRITxt()
    {
        return getString("bankRITxt");
    }
    public void setBankRITxt(String item)
    {
        setString("bankRITxt", item);
    }
    /**
     * Object:扣额表's 借款品种property 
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
        return new BOSObjectType("DC4BCE4A");
    }
}