package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPutPaymentInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractPutPaymentInfo()
    {
        this("id");
    }
    protected AbstractPutPaymentInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.PutPaymentEntryCollection());
    }
    /**
     * Object: 投放付款单 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.PutPaymentEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.PutPaymentEntryCollection)get("entrys");
    }
    /**
     * Object:投放付款单's 是否生成凭证property 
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
     * Object: 投放付款单 's 承租方 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getTenant()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("tenant");
    }
    public void setTenant(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("tenant", item);
    }
    /**
     * Object:投放付款单's 投放总额property 
     */
    public java.math.BigDecimal getTotalAmout()
    {
        return getBigDecimal("totalAmout");
    }
    public void setTotalAmout(java.math.BigDecimal item)
    {
        setBigDecimal("totalAmout", item);
    }
    /**
     * Object: 投放付款单 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getBizNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("bizNumber");
    }
    public void setBizNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("bizNumber", item);
    }
    /**
     * Object: 投放付款单 's 期间 property 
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
     * Object:投放付款单's 预制凭证号property 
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
     * Object:投放付款单's 正式凭证号property 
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
     * Object:投放付款单's 是否红冲property 
     */
    public boolean isIsRed()
    {
        return getBoolean("isRed");
    }
    public void setIsRed(boolean item)
    {
        setBoolean("isRed", item);
    }
    /**
     * Object:投放付款单's 业务场景property 
     */
    public com.kingdee.eas.custom.businessbills.BusinessScenariosEnum getBusinessScenarios()
    {
        return com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.getEnum(getString("businessScenarios"));
    }
    public void setBusinessScenarios(com.kingdee.eas.custom.businessbills.BusinessScenariosEnum item)
    {
		if (item != null) {
        setString("businessScenarios", item.getValue());
		}
    }
    /**
     * Object: 投放付款单 's 公司 property 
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
     * Object:投放付款单's 合同状态property 
     */
    public com.kingdee.eas.custom.businessbills.tenantStatus getStatus()
    {
        return com.kingdee.eas.custom.businessbills.tenantStatus.getEnum(getString("status"));
    }
    public void setStatus(com.kingdee.eas.custom.businessbills.tenantStatus item)
    {
		if (item != null) {
        setString("status", item.getValue());
		}
    }
    /**
     * Object:投放付款单's 首次投放property 
     */
    public boolean isFirstPutPayment()
    {
        return getBoolean("firstPutPayment");
    }
    public void setFirstPutPayment(boolean item)
    {
        setBoolean("firstPutPayment", item);
    }
    /**
     * Object:投放付款单's 是否小微项目property 
     */
    public boolean isIsXW()
    {
        return getBoolean("isXW");
    }
    public void setIsXW(boolean item)
    {
        setBoolean("isXW", item);
    }
    /**
     * Object:投放付款单's 日志IDproperty 
     */
    public String getLogId()
    {
        return getString("logId");
    }
    public void setLogId(String item)
    {
        setString("logId", item);
    }
    /**
     * Object:投放付款单's 接收日期property 
     */
    public java.util.Date getReceDate()
    {
        return getDate("receDate");
    }
    public void setReceDate(java.util.Date item)
    {
        setDate("receDate", item);
    }
    /**
     * Object:投放付款单's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("78113EDE");
    }
}