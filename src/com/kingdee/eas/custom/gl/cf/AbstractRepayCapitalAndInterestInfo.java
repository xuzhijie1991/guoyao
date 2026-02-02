package com.kingdee.eas.custom.gl.cf;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractRepayCapitalAndInterestInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractRepayCapitalAndInterestInfo()
    {
        this("id");
    }
    protected AbstractRepayCapitalAndInterestInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:还本付息's 是否生成凭证property 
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
     * Object:还本付息's 贷款合同编号property 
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
     * Object:还本付息's 是否同业property 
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
     * Object:还本付息's 是否质押property 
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
     * Object:还本付息's 是否担保property 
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
     * Object:还本付息's 实际还本金额(元)property 
     */
    public java.math.BigDecimal getActAmountRC()
    {
        return getBigDecimal("actAmountRC");
    }
    public void setActAmountRC(java.math.BigDecimal item)
    {
        setBigDecimal("actAmountRC", item);
    }
    /**
     * Object: 还本付息 's 还本账户 property 
     */
    public com.kingdee.eas.basedata.assistant.AccountBankInfo getAccountRC()
    {
        return (com.kingdee.eas.basedata.assistant.AccountBankInfo)get("accountRC");
    }
    public void setAccountRC(com.kingdee.eas.basedata.assistant.AccountBankInfo item)
    {
        put("accountRC", item);
    }
    /**
     * Object: 还本付息 's 还本银行 property 
     */
    public com.kingdee.eas.basedata.assistant.BankInfo getBankRC()
    {
        return (com.kingdee.eas.basedata.assistant.BankInfo)get("bankRC");
    }
    public void setBankRC(com.kingdee.eas.basedata.assistant.BankInfo item)
    {
        put("bankRC", item);
    }
    /**
     * Object:还本付息's 还本账号property 
     */
    public String getAccountNumRC()
    {
        return getString("accountNumRC");
    }
    public void setAccountNumRC(String item)
    {
        setString("accountNumRC", item);
    }
    /**
     * Object:还本付息's 实际付息金额(元)property 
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
     * Object: 还本付息 's 付息账户 property 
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
     * Object: 还本付息 's 付息银行 property 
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
     * Object:还本付息's 付息账号property 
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
     * Object: 还本付息 's 会计期间 property 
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
     * Object: 还本付息 's 公司 property 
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
     * Object:还本付息's 记账日期property 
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
     * Object:还本付息's 借款类型property 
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
     * Object:还本付息's 预制证错误信息property 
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
     * Object:还本付息's 是否红冲property 
     */
    public com.kingdee.eas.custom.gl.cf.YesOrNoEnum getIsRedFlush()
    {
        return com.kingdee.eas.custom.gl.cf.YesOrNoEnum.getEnum(getString("isRedFlush"));
    }
    public void setIsRedFlush(com.kingdee.eas.custom.gl.cf.YesOrNoEnum item)
    {
		if (item != null) {
        setString("isRedFlush", item.getValue());
		}
    }
    /**
     * Object:还本付息's 付款类型property 
     */
    public com.kingdee.eas.custom.gl.cf.PayTypeEnum getPayType()
    {
        return com.kingdee.eas.custom.gl.cf.PayTypeEnum.getEnum(getString("payType"));
    }
    public void setPayType(com.kingdee.eas.custom.gl.cf.PayTypeEnum item)
    {
		if (item != null) {
        setString("payType", item.getValue());
		}
    }
    /**
     * Object: 还本付息 's 提款银行 property 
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
     * Object:还本付息's 数据来源property 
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
     * Object:还本付息's 还本银行property 
     */
    public String getBankRCTxt()
    {
        return getString("bankRCTxt");
    }
    public void setBankRCTxt(String item)
    {
        setString("bankRCTxt", item);
    }
    /**
     * Object:还本付息's 付息银行property 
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
     * Object:还本付息's 借款品种property 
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
        return new BOSObjectType("2866B747");
    }
}