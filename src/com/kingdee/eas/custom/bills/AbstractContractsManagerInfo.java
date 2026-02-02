package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractsManagerInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractContractsManagerInfo()
    {
        this("id");
    }
    protected AbstractContractsManagerInfo(String pkField)
    {
        super(pkField);
        put("RevCalEntry", new com.kingdee.eas.custom.bills.ContractsManagerRevCalEntryCollection());
        put("BasicEntry", new com.kingdee.eas.custom.bills.ContractsManagerBasicEntryCollection());
        put("OtherEntrys", new com.kingdee.eas.custom.bills.ContractsManagerOtherEntryCollection());
        put("Entrys", new com.kingdee.eas.custom.bills.ContractsManagerEntryCollection());
        put("CashEntry", new com.kingdee.eas.custom.bills.ContractsManagerCashEntryCollection());
    }
    /**
     * Object:合同管理's 是否生成凭证property 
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
     * Object: 合同管理 's 租金变更分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerOtherEntryCollection getOtherEntrys()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerOtherEntryCollection)get("OtherEntrys");
    }
    /**
     * Object: 合同管理 's 公司名称 property 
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
     * Object: 合同管理 's 部门 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getDepart()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("depart");
    }
    public void setDepart(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("depart", item);
    }
    /**
     * Object: 合同管理 's 承租人 property 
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
     * Object: 合同管理 's 供应商 property 
     */
    public com.kingdee.eas.basedata.master.cssp.SupplierInfo getSupplier()
    {
        return (com.kingdee.eas.basedata.master.cssp.SupplierInfo)get("supplier");
    }
    public void setSupplier(com.kingdee.eas.basedata.master.cssp.SupplierInfo item)
    {
        put("supplier", item);
    }
    /**
     * Object:合同管理's 起租日property 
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
     * Object:合同管理's 到期日property 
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
     * Object:合同管理's 设备款property 
     */
    public java.math.BigDecimal getEuipment()
    {
        return getBigDecimal("euipment");
    }
    public void setEuipment(java.math.BigDecimal item)
    {
        setBigDecimal("euipment", item);
    }
    /**
     * Object:合同管理's 保证金property 
     */
    public java.math.BigDecimal getDeposit()
    {
        return getBigDecimal("deposit");
    }
    public void setDeposit(java.math.BigDecimal item)
    {
        setBigDecimal("deposit", item);
    }
    /**
     * Object:合同管理's 首付款property 
     */
    public java.math.BigDecimal getInitialPayment()
    {
        return getBigDecimal("initialPayment");
    }
    public void setInitialPayment(java.math.BigDecimal item)
    {
        setBigDecimal("initialPayment", item);
    }
    /**
     * Object:合同管理's 留购价property 
     */
    public java.math.BigDecimal getHirePurchase()
    {
        return getBigDecimal("hirePurchase");
    }
    public void setHirePurchase(java.math.BigDecimal item)
    {
        setBigDecimal("hirePurchase", item);
    }
    /**
     * Object:合同管理's 净融资额property 
     */
    public java.math.BigDecimal getNetfinancing()
    {
        return getBigDecimal("netfinancing");
    }
    public void setNetfinancing(java.math.BigDecimal item)
    {
        setBigDecimal("netfinancing", item);
    }
    /**
     * Object:合同管理's 手续费property 
     */
    public java.math.BigDecimal getCharge()
    {
        return getBigDecimal("charge");
    }
    public void setCharge(java.math.BigDecimal item)
    {
        setBigDecimal("charge", item);
    }
    /**
     * Object:合同管理's 咨询费property 
     */
    public java.math.BigDecimal getConsult()
    {
        return getBigDecimal("consult");
    }
    public void setConsult(java.math.BigDecimal item)
    {
        setBigDecimal("consult", item);
    }
    /**
     * Object:合同管理's 返利收入property 
     */
    public java.math.BigDecimal getRebate()
    {
        return getBigDecimal("rebate");
    }
    public void setRebate(java.math.BigDecimal item)
    {
        setBigDecimal("rebate", item);
    }
    /**
     * Object:合同管理's 其他收入property 
     */
    public java.math.BigDecimal getOtherAmount()
    {
        return getBigDecimal("otherAmount");
    }
    public void setOtherAmount(java.math.BigDecimal item)
    {
        setBigDecimal("otherAmount", item);
    }
    /**
     * Object:合同管理's 租金总额property 
     */
    public java.math.BigDecimal getTotalRent()
    {
        return getBigDecimal("totalRent");
    }
    public void setTotalRent(java.math.BigDecimal item)
    {
        setBigDecimal("totalRent", item);
    }
    /**
     * Object:合同管理's 利息总额property 
     */
    public java.math.BigDecimal getTotalInterest()
    {
        return getBigDecimal("totalInterest");
    }
    public void setTotalInterest(java.math.BigDecimal item)
    {
        setBigDecimal("totalInterest", item);
    }
    /**
     * Object:合同管理's 税后利息property 
     */
    public java.math.BigDecimal getTotalInterestNoTax()
    {
        return getBigDecimal("totalInterestNoTax");
    }
    public void setTotalInterestNoTax(java.math.BigDecimal item)
    {
        setBigDecimal("totalInterestNoTax", item);
    }
    /**
     * Object:合同管理's 资产包property 
     */
    public String getPackageName()
    {
        return getString("packageName");
    }
    public void setPackageName(String item)
    {
        setString("packageName", item);
    }
    /**
     * Object:合同管理's 封包日property 
     */
    public java.util.Date getPackageDate()
    {
        return getDate("packageDate");
    }
    public void setPackageDate(java.util.Date item)
    {
        setDate("packageDate", item);
    }
    /**
     * Object:合同管理's 发行日property 
     */
    public java.util.Date getPublishDate()
    {
        return getDate("publishDate");
    }
    public void setPublishDate(java.util.Date item)
    {
        setDate("publishDate", item);
    }
    /**
     * Object:合同管理's 出表日property 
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
     * Object:合同管理's 出表比例property 
     */
    public String getExportRate()
    {
        return getString("exportRate");
    }
    public void setExportRate(String item)
    {
        setString("exportRate", item);
    }
    /**
     * Object:合同管理's 计息状态property 
     */
    public com.kingdee.eas.custom.businessbills.interestState getInterestState()
    {
        return com.kingdee.eas.custom.businessbills.interestState.getEnum(getString("interestState"));
    }
    public void setInterestState(com.kingdee.eas.custom.businessbills.interestState item)
    {
		if (item != null) {
        setString("interestState", item.getValue());
		}
    }
    /**
     * Object: 合同管理 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenantBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenantBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenantBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:合同管理's 当前状态property 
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
     * Object:合同管理's 合同名称property 
     */
    public String getName()
    {
        return getString("name");
    }
    public void setName(String item)
    {
        setString("name", item);
    }
    /**
     * Object:合同管理's 项目编号property 
     */
    public String getProjectNum()
    {
        return getString("projectNum");
    }
    public void setProjectNum(String item)
    {
        setString("projectNum", item);
    }
    /**
     * Object:合同管理's 是否接口导入property 
     */
    public boolean isIsImport()
    {
        return getBoolean("isImport");
    }
    public void setIsImport(boolean item)
    {
        setBoolean("isImport", item);
    }
    /**
     * Object: 合同管理 's 业务部 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getDepartment()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("department");
    }
    public void setDepartment(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("department", item);
    }
    /**
     * Object: 合同管理 's 业务子部 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getSubDepartment()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("subDepartment");
    }
    public void setSubDepartment(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("subDepartment", item);
    }
    /**
     * Object:合同管理's 还租频率property 
     */
    public java.math.BigDecimal getAlsoRentInt()
    {
        return getBigDecimal("alsoRentInt");
    }
    public void setAlsoRentInt(java.math.BigDecimal item)
    {
        setBigDecimal("alsoRentInt", item);
    }
    /**
     * Object:合同管理's 自有资金/借款投放金额property 
     */
    public java.math.BigDecimal getInvestment()
    {
        return getBigDecimal("Investment");
    }
    public void setInvestment(java.math.BigDecimal item)
    {
        setBigDecimal("Investment", item);
    }
    /**
     * Object:合同管理's 行业一级分类property 
     */
    public String getIndustryG1()
    {
        return getString("industryG1");
    }
    public void setIndustryG1(String item)
    {
        setString("industryG1", item);
    }
    /**
     * Object:合同管理's 行业二级分类property 
     */
    public String getIndustryG2()
    {
        return getString("industryG2");
    }
    public void setIndustryG2(String item)
    {
        setString("industryG2", item);
    }
    /**
     * Object:合同管理's 行业三级分类property 
     */
    public String getIndustryG3()
    {
        return getString("industryG3");
    }
    public void setIndustryG3(String item)
    {
        setString("industryG3", item);
    }
    /**
     * Object:合同管理's 版本号property 
     */
    public java.math.BigDecimal getVersion()
    {
        return getBigDecimal("version");
    }
    public void setVersion(java.math.BigDecimal item)
    {
        setBigDecimal("version", item);
    }
    /**
     * Object:合同管理's 是否最新版本property 
     */
    public boolean isIsLast()
    {
        return getBoolean("isLast");
    }
    public void setIsLast(boolean item)
    {
        setBoolean("isLast", item);
    }
    /**
     * Object:合同管理's 是否考核版本property 
     */
    public boolean isIsCheck()
    {
        return getBoolean("isCheck");
    }
    public void setIsCheck(boolean item)
    {
        setBoolean("isCheck", item);
    }
    /**
     * Object: 合同管理 's 现金流分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerCashEntryCollection getCashEntry()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerCashEntryCollection)get("CashEntry");
    }
    /**
     * Object:合同管理's 租金还款方式property 
     */
    public String getPayType()
    {
        return getString("payType");
    }
    public void setPayType(String item)
    {
        setString("payType", item);
    }
    /**
     * Object: 合同管理 's 项目 property 
     */
    public com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo getProject()
    {
        return (com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo)get("project");
    }
    public void setProject(com.kingdee.eas.basedata.master.auxacct.GeneralAsstActTypeInfo item)
    {
        put("project", item);
    }
    /**
     * Object:合同管理's eleasingIDproperty 
     */
    public String getEleasingId()
    {
        return getString("eleasingId");
    }
    public void setEleasingId(String item)
    {
        setString("eleasingId", item);
    }
    /**
     * Object:合同管理's 税号property 
     */
    public String getTaxNumber()
    {
        return getString("taxNumber");
    }
    public void setTaxNumber(String item)
    {
        setString("taxNumber", item);
    }
    /**
     * Object:合同管理's 地址电话property 
     */
    public String getAddressAndPhone()
    {
        return getString("addressAndPhone");
    }
    public void setAddressAndPhone(String item)
    {
        setString("addressAndPhone", item);
    }
    /**
     * Object:合同管理's 银行账号property 
     */
    public String getBankAccount()
    {
        return getString("bankAccount");
    }
    public void setBankAccount(String item)
    {
        setString("bankAccount", item);
    }
    /**
     * Object:合同管理's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    /**
     * Object:合同管理's 保险费收入property 
     */
    public java.math.BigDecimal getPremiumIn()
    {
        return getBigDecimal("premiumIn");
    }
    public void setPremiumIn(java.math.BigDecimal item)
    {
        setBigDecimal("premiumIn", item);
    }
    /**
     * Object:合同管理's 保险费支出property 
     */
    public java.math.BigDecimal getPremiumOut()
    {
        return getBigDecimal("premiumOut");
    }
    public void setPremiumOut(java.math.BigDecimal item)
    {
        setBigDecimal("premiumOut", item);
    }
    /**
     * Object:合同管理's 发票类型property 
     */
    public com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum getInvType()
    {
        return com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum.getEnum(getInt("invType"));
    }
    public void setInvType(com.kingdee.eas.basedata.scm.common.InvoiceTypeEnum item)
    {
		if (item != null) {
        setInt("invType", item.getValue());
		}
    }
    /**
     * Object:合同管理's 开票地址property 
     */
    public String getAddress()
    {
        return getString("address");
    }
    public void setAddress(String item)
    {
        setString("address", item);
    }
    /**
     * Object:合同管理's 纳税人识别号property 
     */
    public String getTaxCoding()
    {
        return getString("taxCoding");
    }
    public void setTaxCoding(String item)
    {
        setString("taxCoding", item);
    }
    /**
     * Object:合同管理's 开户银行property 
     */
    public String getOpenBank()
    {
        return getString("openBank");
    }
    public void setOpenBank(String item)
    {
        setString("openBank", item);
    }
    /**
     * Object:合同管理's 开户账号property 
     */
    public String getCardBank()
    {
        return getString("cardBank");
    }
    public void setCardBank(String item)
    {
        setString("cardBank", item);
    }
    /**
     * Object:合同管理's 开票电话property 
     */
    public String getTelephone()
    {
        return getString("telephone");
    }
    public void setTelephone(String item)
    {
        setString("telephone", item);
    }
    /**
     * Object:合同管理's 调息方式property 
     */
    public String getAdjustInterestWay()
    {
        return getString("adjustInterestWay");
    }
    public void setAdjustInterestWay(String item)
    {
        setString("adjustInterestWay", item);
    }
    /**
     * Object:合同管理's 调息时点property 
     */
    public String getAdjustInterestTime()
    {
        return getString("adjustInterestTime");
    }
    public void setAdjustInterestTime(String item)
    {
        setString("adjustInterestTime", item);
    }
    /**
     * Object: 合同管理 's 租金序列分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerEntryCollection)get("Entrys");
    }
    /**
     * Object: 合同管理 's 基础资产分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerBasicEntryCollection getBasicEntry()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerBasicEntryCollection)get("BasicEntry");
    }
    /**
     * Object:合同管理's IRR(月%)property 
     */
    public java.math.BigDecimal getIRR()
    {
        return getBigDecimal("IRR");
    }
    public void setIRR(java.math.BigDecimal item)
    {
        setBigDecimal("IRR", item);
    }
    /**
     * Object:合同管理's XIRR(%)property 
     */
    public java.math.BigDecimal getXIRR()
    {
        return getBigDecimal("XIRR");
    }
    public void setXIRR(java.math.BigDecimal item)
    {
        setBigDecimal("XIRR", item);
    }
    /**
     * Object:合同管理's 年利率(%)property 
     */
    public java.math.BigDecimal getInterestRate()
    {
        return getBigDecimal("interestRate");
    }
    public void setInterestRate(java.math.BigDecimal item)
    {
        setBigDecimal("interestRate", item);
    }
    /**
     * Object: 合同管理 's 收入分布分录 property 
     */
    public com.kingdee.eas.custom.bills.ContractsManagerRevCalEntryCollection getRevCalEntry()
    {
        return (com.kingdee.eas.custom.bills.ContractsManagerRevCalEntryCollection)get("RevCalEntry");
    }
    /**
     * Object:合同管理's 是否分摊property 
     */
    public boolean isIsNotShare()
    {
        return getBoolean("isNotShare");
    }
    public void setIsNotShare(boolean item)
    {
        setBoolean("isNotShare", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("0F938C73");
    }
}