package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractPackageInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractContractPackageInfo()
    {
        this("id");
    }
    protected AbstractContractPackageInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.ContractPackageEntryCollection());
        put("RentCount", new com.kingdee.eas.custom.bills.ContractPackageRentCountCollection());
    }
    /**
     * Object: 合同封包 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractPackageEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.ContractPackageEntryCollection)get("entrys");
    }
    /**
     * Object:合同封包's 是否生成凭证property 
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
     * Object:合同封包's 资产包名称property 
     */
    public String getAssetBundleName()
    {
        return getString("assetBundleName");
    }
    public void setAssetBundleName(String item)
    {
        setString("assetBundleName", item);
    }
    /**
     * Object:合同封包's 封包日property 
     */
    public java.util.Date getPacketDate()
    {
        return getDate("packetDate");
    }
    public void setPacketDate(java.util.Date item)
    {
        setDate("packetDate", item);
    }
    /**
     * Object:合同封包's 出表日property 
     */
    public java.util.Date getDepartureDate()
    {
        return getDate("departureDate");
    }
    public void setDepartureDate(java.util.Date item)
    {
        setDate("departureDate", item);
    }
    /**
     * Object:合同封包's 回表日property 
     */
    public java.util.Date getBackDate()
    {
        return getDate("backDate");
    }
    public void setBackDate(java.util.Date item)
    {
        setDate("backDate", item);
    }
    /**
     * Object:合同封包's 发行日property 
     */
    public java.util.Date getIssueDate()
    {
        return getDate("issueDate");
    }
    public void setIssueDate(java.util.Date item)
    {
        setDate("issueDate", item);
    }
    /**
     * Object: 合同封包 's 租金合计 property 
     */
    public com.kingdee.eas.custom.bills.ContractPackageRentCountCollection getRentCount()
    {
        return (com.kingdee.eas.custom.bills.ContractPackageRentCountCollection)get("RentCount");
    }
    /**
     * Object: 合同封包 's 公司简称 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("CE7C144D");
    }
}