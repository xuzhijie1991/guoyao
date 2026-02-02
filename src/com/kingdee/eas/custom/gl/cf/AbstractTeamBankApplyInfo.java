package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractTeamBankApplyInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractTeamBankApplyInfo()
    {
        this("id");
    }
    protected AbstractTeamBankApplyInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:银团提款申请's 是否生成凭证property 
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
     * Object:银团提款申请's 贷款合同编号property 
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
     * Object:银团提款申请's 是否同业property 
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
     * Object:银团提款申请's 是否质押property 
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
     * Object:银团提款申请's 是否担保property 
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
     * Object: 银团提款申请 's 牵头行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getLeaderBank()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("leaderBank");
    }
    public void setLeaderBank(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("leaderBank", item);
    }
    /**
     * Object:银团提款申请's 银团名称property 
     */
    public String getTbName()
    {
        return getString("tbName");
    }
    public void setTbName(String item)
    {
        setString("tbName", item);
    }
    /**
     * Object: 银团提款申请 's 提款银行 property 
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
     * Object: 银团提款申请 's 提款账户 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccount()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("account");
    }
    public void setAccount(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("account", item);
    }
    /**
     * Object:银团提款申请's 提款账号property 
     */
    public String getAccountNum()
    {
        return getString("accountNum");
    }
    public void setAccountNum(String item)
    {
        setString("accountNum", item);
    }
    /**
     * Object:银团提款申请's 贷款金额property 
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
     * Object: 银团提款申请 's 币种 property 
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
     * Object:银团提款申请's 借款类型property 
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
     * Object:银团提款申请's 授信品种property 
     */
    public String getLoanKind()
    {
        return getString("loanKind");
    }
    public void setLoanKind(String item)
    {
        setString("loanKind", item);
    }
    /**
     * Object:银团提款申请's 是否计提property 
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
     * Object:银团提款申请's 授信总额度property 
     */
    public java.math.BigDecimal getLoanAmount()
    {
        return getBigDecimal("loanAmount");
    }
    public void setLoanAmount(java.math.BigDecimal item)
    {
        setBigDecimal("loanAmount", item);
    }
    /**
     * Object: 银团提款申请 's 会计期间 property 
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
     * Object: 银团提款申请 's 公司 property 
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
     * Object:银团提款申请's 记账日期property 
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
     * Object:银团提款申请's 预制证错误信息property 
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
     * Object:银团提款申请's 授信编号property 
     */
    public String getLoanNum()
    {
        return getString("loanNum");
    }
    public void setLoanNum(String item)
    {
        setString("loanNum", item);
    }
    /**
     * Object:银团提款申请's 数据来源property 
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
        return new BOSObjectType("2B96DD2E");
    }
}