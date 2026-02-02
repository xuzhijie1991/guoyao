package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPayComfirmInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractPayComfirmInfo()
    {
        this("id");
    }
    protected AbstractPayComfirmInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.PayComfirmEntryCollection());
    }
    /**
     * Object: 应付单 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.PayComfirmEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.PayComfirmEntryCollection)get("entrys");
    }
    /**
     * Object:应付单's 是否生成凭证property 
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
     * Object: 应付单 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContract()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contract");
    }
    public void setContract(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contract", item);
    }
    /**
     * Object:应付单's 业务类型property 
     */
    public String getBizType()
    {
        return getString("bizType");
    }
    public void setBizType(String item)
    {
        setString("bizType", item);
    }
    /**
     * Object: 应付单 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getTenant()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("tenant");
    }
    public void setTenant(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("tenant", item);
    }
    /**
     * Object:应付单's 总金额property 
     */
    public java.math.BigDecimal getTotalAmount()
    {
        return getBigDecimal("totalAmount");
    }
    public void setTotalAmount(java.math.BigDecimal item)
    {
        setBigDecimal("totalAmount", item);
    }
    /**
     * Object:应付单's 是否红冲property 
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
     * Object: 应付单 's 公司 property 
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
     * Object:应付单's 出表日property 
     */
    public java.util.Date getExportDate()
    {
        return getDate("exportDate");
    }
    public void setExportDate(java.util.Date item)
    {
        setDate("exportDate", item);
    }
    /**
     * Object:应付单's 起租日property 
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
     * Object:应付单's 合同状态property 
     */
    public com.kingdee.eas.custom.businessbills.tenantStatus getContractStatus()
    {
        return com.kingdee.eas.custom.businessbills.tenantStatus.getEnum(getString("contractStatus"));
    }
    public void setContractStatus(com.kingdee.eas.custom.businessbills.tenantStatus item)
    {
		if (item != null) {
        setString("contractStatus", item.getValue());
		}
    }
    /**
     * Object:应付单's 日志IDproperty 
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
     * Object:应付单's 接收日期property 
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
     * Object:应付单's 凭证信息property 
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
        return new BOSObjectType("51A5105E");
    }
}