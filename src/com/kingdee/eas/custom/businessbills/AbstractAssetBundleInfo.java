package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractAssetBundleInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractAssetBundleInfo()
    {
        this("id");
    }
    protected AbstractAssetBundleInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:资产封包's 是否生成凭证property 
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
     * Object:资产封包's 合同号property 
     */
    public String getContractNumber()
    {
        return getString("contractNumber");
    }
    public void setContractNumber(String item)
    {
        setString("contractNumber", item);
    }
    /**
     * Object: 资产封包 's 承租人 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getLessee()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("lessee");
    }
    public void setLessee(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("lessee", item);
    }
    /**
     * Object:资产封包's 封包日期property 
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
     * Object:资产封包's 一级property 
     */
    public String getLevelONE()
    {
        return getString("levelONE");
    }
    public void setLevelONE(String item)
    {
        setString("levelONE", item);
    }
    /**
     * Object:资产封包's 二级property 
     */
    public String getLevelTWO()
    {
        return getString("levelTWO");
    }
    public void setLevelTWO(String item)
    {
        setString("levelTWO", item);
    }
    /**
     * Object:资产封包's 三级property 
     */
    public String getLevelTHREE()
    {
        return getString("levelTHREE");
    }
    public void setLevelTHREE(String item)
    {
        setString("levelTHREE", item);
    }
    /**
     * Object:资产封包's 发行日期property 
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
     * Object:资产封包's 出表日期property 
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
     * Object:资产封包's 资产包名称property 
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
     * Object:资产封包's 出表比例property 
     */
    public java.math.BigDecimal getDepartureRate()
    {
        return getBigDecimal("departureRate");
    }
    public void setDepartureRate(java.math.BigDecimal item)
    {
        setBigDecimal("departureRate", item);
    }
    /**
     * Object:资产封包's 预制凭证号property 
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
     * Object:资产封包's 正式凭证号property 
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
     * Object: 资产封包 's 公司名称 property 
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
     * Object: 资产封包 's 合同号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNo()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNo");
    }
    public void setContractNo(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNo", item);
    }
    /**
     * Object:资产封包's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F6B719CB");
    }
}