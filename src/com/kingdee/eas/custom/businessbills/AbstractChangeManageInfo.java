package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractChangeManageInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractChangeManageInfo()
    {
        this("id");
    }
    protected AbstractChangeManageInfo(String pkField)
    {
        super(pkField);
        put("AssEntrys", new com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection());
        put("entrys", new com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection());
        put("OtherEntrys", new com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryCollection());
    }
    /**
     * Object: 变更管理 's 租金序列变更分录 property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageEntryCollection)get("entrys");
    }
    /**
     * Object:变更管理's 是否生成凭证property 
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
     * Object: 变更管理 's 资金计划变更分录 property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection getAssEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageAssEntryCollection)get("AssEntrys");
    }
    /**
     * Object: 变更管理 's 其它资料分录 property 
     */
    public com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryCollection getOtherEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ChangeManageOtherEntryCollection)get("OtherEntrys");
    }
    /**
     * Object: 变更管理 's 业务合同编码 property 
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
     * Object:变更管理's 业务类型（前）property 
     */
    public String getBizTypeBefore()
    {
        return getString("bizTypeBefore");
    }
    public void setBizTypeBefore(String item)
    {
        setString("bizTypeBefore", item);
    }
    /**
     * Object:变更管理's 起租日（前）property 
     */
    public java.util.Date getStartDateBefore()
    {
        return getDate("startDateBefore");
    }
    public void setStartDateBefore(java.util.Date item)
    {
        setDate("startDateBefore", item);
    }
    /**
     * Object:变更管理's 到期日（前）property 
     */
    public java.util.Date getEndDateBefore()
    {
        return getDate("endDateBefore");
    }
    public void setEndDateBefore(java.util.Date item)
    {
        setDate("endDateBefore", item);
    }
    /**
     * Object:变更管理's 设备款（前）property 
     */
    public java.math.BigDecimal getEquipmentBefore()
    {
        return getBigDecimal("equipmentBefore");
    }
    public void setEquipmentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("equipmentBefore", item);
    }
    /**
     * Object:变更管理's 租金总额（前）property 
     */
    public java.math.BigDecimal getTotalRentBefore()
    {
        return getBigDecimal("totalRentBefore");
    }
    public void setTotalRentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("totalRentBefore", item);
    }
    /**
     * Object:变更管理's 利息总额（前）property 
     */
    public java.math.BigDecimal getTotalInterestBefore()
    {
        return getBigDecimal("totalInterestBefore");
    }
    public void setTotalInterestBefore(java.math.BigDecimal item)
    {
        setBigDecimal("totalInterestBefore", item);
    }
    /**
     * Object:变更管理's 税后利息（前）property 
     */
    public java.math.BigDecimal getNoTaxTotalRentBefore()
    {
        return getBigDecimal("noTaxTotalRentBefore");
    }
    public void setNoTaxTotalRentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxTotalRentBefore", item);
    }
    /**
     * Object:变更管理's 保证金（前）property 
     */
    public java.math.BigDecimal getDepositBefore()
    {
        return getBigDecimal("depositBefore");
    }
    public void setDepositBefore(java.math.BigDecimal item)
    {
        setBigDecimal("depositBefore", item);
    }
    /**
     * Object:变更管理's 首付款（前）property 
     */
    public java.math.BigDecimal getInitialPaymentBefore()
    {
        return getBigDecimal("initialPaymentBefore");
    }
    public void setInitialPaymentBefore(java.math.BigDecimal item)
    {
        setBigDecimal("initialPaymentBefore", item);
    }
    /**
     * Object:变更管理's 留购价（前）property 
     */
    public java.math.BigDecimal getHirePurchaseBefore()
    {
        return getBigDecimal("hirePurchaseBefore");
    }
    public void setHirePurchaseBefore(java.math.BigDecimal item)
    {
        setBigDecimal("hirePurchaseBefore", item);
    }
    /**
     * Object:变更管理's 手续费（前）property 
     */
    public java.math.BigDecimal getChargeBefore()
    {
        return getBigDecimal("chargeBefore");
    }
    public void setChargeBefore(java.math.BigDecimal item)
    {
        setBigDecimal("chargeBefore", item);
    }
    /**
     * Object:变更管理's 咨询费（前）property 
     */
    public java.math.BigDecimal getConsultBefore()
    {
        return getBigDecimal("consultBefore");
    }
    public void setConsultBefore(java.math.BigDecimal item)
    {
        setBigDecimal("consultBefore", item);
    }
    /**
     * Object:变更管理's 保险费收入（前）property 
     */
    public java.math.BigDecimal getInsuranceLesseeBefore()
    {
        return getBigDecimal("insuranceLesseeBefore");
    }
    public void setInsuranceLesseeBefore(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLesseeBefore", item);
    }
    /**
     * Object:变更管理's 保险费支出（前）property 
     */
    public java.math.BigDecimal getInsuranceLessorBefore()
    {
        return getBigDecimal("insuranceLessorBefore");
    }
    public void setInsuranceLessorBefore(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLessorBefore", item);
    }
    /**
     * Object:变更管理's 返利收入（前）property 
     */
    public java.math.BigDecimal getRebateBefore()
    {
        return getBigDecimal("rebateBefore");
    }
    public void setRebateBefore(java.math.BigDecimal item)
    {
        setBigDecimal("rebateBefore", item);
    }
    /**
     * Object:变更管理's 其他收入（前）property 
     */
    public java.math.BigDecimal getOtherAmountBefore()
    {
        return getBigDecimal("otherAmountBefore");
    }
    public void setOtherAmountBefore(java.math.BigDecimal item)
    {
        setBigDecimal("otherAmountBefore", item);
    }
    /**
     * Object:变更管理's 其他支出（前）property 
     */
    public java.math.BigDecimal getOtherOutBefore()
    {
        return getBigDecimal("otherOutBefore");
    }
    public void setOtherOutBefore(java.math.BigDecimal item)
    {
        setBigDecimal("otherOutBefore", item);
    }
    /**
     * Object: 变更管理 's 业务类型（后） property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getBizTypeAfter()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("bizTypeAfter");
    }
    public void setBizTypeAfter(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("bizTypeAfter", item);
    }
    /**
     * Object:变更管理's 起租日（后）property 
     */
    public java.util.Date getStartDateAfter()
    {
        return getDate("startDateAfter");
    }
    public void setStartDateAfter(java.util.Date item)
    {
        setDate("startDateAfter", item);
    }
    /**
     * Object:变更管理's 到期日（后）property 
     */
    public java.util.Date getEndDateAfter()
    {
        return getDate("endDateAfter");
    }
    public void setEndDateAfter(java.util.Date item)
    {
        setDate("endDateAfter", item);
    }
    /**
     * Object:变更管理's 设备款（后）property 
     */
    public java.math.BigDecimal getEquipmentAfter()
    {
        return getBigDecimal("equipmentAfter");
    }
    public void setEquipmentAfter(java.math.BigDecimal item)
    {
        setBigDecimal("equipmentAfter", item);
    }
    /**
     * Object:变更管理's 租金总额（后）property 
     */
    public java.math.BigDecimal getTotalRentAfter()
    {
        return getBigDecimal("totalRentAfter");
    }
    public void setTotalRentAfter(java.math.BigDecimal item)
    {
        setBigDecimal("totalRentAfter", item);
    }
    /**
     * Object:变更管理's 利息总额（后）property 
     */
    public java.math.BigDecimal getTotalInterestAfter()
    {
        return getBigDecimal("totalInterestAfter");
    }
    public void setTotalInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("totalInterestAfter", item);
    }
    /**
     * Object:变更管理's 税后利息（后）property 
     */
    public java.math.BigDecimal getNoTaxTotalInterestAfter()
    {
        return getBigDecimal("noTaxTotalInterestAfter");
    }
    public void setNoTaxTotalInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxTotalInterestAfter", item);
    }
    /**
     * Object:变更管理's 保证金（后）property 
     */
    public java.math.BigDecimal getDepositAfter()
    {
        return getBigDecimal("depositAfter");
    }
    public void setDepositAfter(java.math.BigDecimal item)
    {
        setBigDecimal("depositAfter", item);
    }
    /**
     * Object:变更管理's 首付款（后）property 
     */
    public java.math.BigDecimal getInitialPaymentAfter()
    {
        return getBigDecimal("initialPaymentAfter");
    }
    public void setInitialPaymentAfter(java.math.BigDecimal item)
    {
        setBigDecimal("initialPaymentAfter", item);
    }
    /**
     * Object:变更管理's 留购价（后）property 
     */
    public java.math.BigDecimal getHirePurchaseAfter()
    {
        return getBigDecimal("hirePurchaseAfter");
    }
    public void setHirePurchaseAfter(java.math.BigDecimal item)
    {
        setBigDecimal("hirePurchaseAfter", item);
    }
    /**
     * Object:变更管理's 手续费（后）property 
     */
    public java.math.BigDecimal getChargeAfter()
    {
        return getBigDecimal("chargeAfter");
    }
    public void setChargeAfter(java.math.BigDecimal item)
    {
        setBigDecimal("chargeAfter", item);
    }
    /**
     * Object:变更管理's 咨询费（后）property 
     */
    public java.math.BigDecimal getConsultAfter()
    {
        return getBigDecimal("consultAfter");
    }
    public void setConsultAfter(java.math.BigDecimal item)
    {
        setBigDecimal("consultAfter", item);
    }
    /**
     * Object:变更管理's 返利收入（后）property 
     */
    public java.math.BigDecimal getRebateAfter()
    {
        return getBigDecimal("rebateAfter");
    }
    public void setRebateAfter(java.math.BigDecimal item)
    {
        setBigDecimal("rebateAfter", item);
    }
    /**
     * Object:变更管理's 其他收入（后）property 
     */
    public java.math.BigDecimal getOtherAmountAfter()
    {
        return getBigDecimal("otherAmountAfter");
    }
    public void setOtherAmountAfter(java.math.BigDecimal item)
    {
        setBigDecimal("otherAmountAfter", item);
    }
    /**
     * Object:变更管理's 其他支出（后）property 
     */
    public java.math.BigDecimal getOtherOutAfter()
    {
        return getBigDecimal("otherOutAfter");
    }
    public void setOtherOutAfter(java.math.BigDecimal item)
    {
        setBigDecimal("otherOutAfter", item);
    }
    /**
     * Object:变更管理's 保险费收入（后）property 
     */
    public java.math.BigDecimal getInsuranceLesseeAfter()
    {
        return getBigDecimal("insuranceLesseeAfter");
    }
    public void setInsuranceLesseeAfter(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLesseeAfter", item);
    }
    /**
     * Object:变更管理's 保险费支出（后）property 
     */
    public java.math.BigDecimal getInsuranceLessorAfter()
    {
        return getBigDecimal("insuranceLessorAfter");
    }
    public void setInsuranceLessorAfter(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLessorAfter", item);
    }
    /**
     * Object:变更管理's 设备款（差）property 
     */
    public java.math.BigDecimal getEquipment()
    {
        return getBigDecimal("equipment");
    }
    public void setEquipment(java.math.BigDecimal item)
    {
        setBigDecimal("equipment", item);
    }
    /**
     * Object:变更管理's 租金总额（差）property 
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
     * Object:变更管理's 利息总额（差）property 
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
     * Object:变更管理's 税后利息（差）property 
     */
    public java.math.BigDecimal getNoTaxTotalInterest()
    {
        return getBigDecimal("noTaxTotalInterest");
    }
    public void setNoTaxTotalInterest(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxTotalInterest", item);
    }
    /**
     * Object:变更管理's 保证金（差）property 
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
     * Object:变更管理's 首付款（差）property 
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
     * Object:变更管理's 留购价（差）property 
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
     * Object:变更管理's 手续费（差）property 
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
     * Object:变更管理's 咨询费（差）property 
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
     * Object:变更管理's 返利收入（差）property 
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
     * Object:变更管理's 其他收入（差）property 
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
     * Object:变更管理's 其他支出（差）property 
     */
    public java.math.BigDecimal getOtherOut()
    {
        return getBigDecimal("otherOut");
    }
    public void setOtherOut(java.math.BigDecimal item)
    {
        setBigDecimal("otherOut", item);
    }
    /**
     * Object:变更管理's 保险费收入（差）property 
     */
    public java.math.BigDecimal getInsuranceLessee()
    {
        return getBigDecimal("insuranceLessee");
    }
    public void setInsuranceLessee(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLessee", item);
    }
    /**
     * Object:变更管理's 保险费支出（差）property 
     */
    public java.math.BigDecimal getInsuranceLessor()
    {
        return getBigDecimal("insuranceLessor");
    }
    public void setInsuranceLessor(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLessor", item);
    }
    /**
     * Object:变更管理's 变更前版本property 
     */
    public java.math.BigDecimal getVersionBefore()
    {
        return getBigDecimal("versionBefore");
    }
    public void setVersionBefore(java.math.BigDecimal item)
    {
        setBigDecimal("versionBefore", item);
    }
    /**
     * Object:变更管理's 变更后版本property 
     */
    public java.math.BigDecimal getVersionAfter()
    {
        return getBigDecimal("versionAfter");
    }
    public void setVersionAfter(java.math.BigDecimal item)
    {
        setBigDecimal("versionAfter", item);
    }
    /**
     * Object: 变更管理 's 公司简称 property 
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
     * Object: 变更管理 's 部门 property 
     */
    public com.kingdee.eas.custom.basedata.DepartmentInfo getDepart()
    {
        return (com.kingdee.eas.custom.basedata.DepartmentInfo)get("depart");
    }
    public void setDepart(com.kingdee.eas.custom.basedata.DepartmentInfo item)
    {
        put("depart", item);
    }
    /**
     * Object: 变更管理 's 承租人 property 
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
     * Object:变更管理's 调息方式property 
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
     * Object:变更管理's 调息时点property 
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
     * Object: 变更管理 's 业务部 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getBizDepart()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("bizDepart");
    }
    public void setBizDepart(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("bizDepart", item);
    }
    /**
     * Object: 变更管理 's 业务子部 property 
     */
    public com.kingdee.eas.basedata.org.AdminOrgUnitInfo getSubBizDepart()
    {
        return (com.kingdee.eas.basedata.org.AdminOrgUnitInfo)get("subBizDepart");
    }
    public void setSubBizDepart(com.kingdee.eas.basedata.org.AdminOrgUnitInfo item)
    {
        put("subBizDepart", item);
    }
    /**
     * Object:变更管理's 来源系统property 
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
     * Object:变更管理's 项目名称property 
     */
    public String getProjectName()
    {
        return getString("projectName");
    }
    public void setProjectName(String item)
    {
        setString("projectName", item);
    }
    /**
     * Object:变更管理's 租金还款方式property 
     */
    public String getPeriodType()
    {
        return getString("periodType");
    }
    public void setPeriodType(String item)
    {
        setString("periodType", item);
    }
    /**
     * Object:变更管理's 还租频率property 
     */
    public String getAlsoRentInt()
    {
        return getString("alsoRentInt");
    }
    public void setAlsoRentInt(String item)
    {
        setString("alsoRentInt", item);
    }
    /**
     * Object:变更管理's 发票类型property 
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
     * Object:变更管理's 开票地址property 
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
     * Object:变更管理's 纳税人类型property 
     */
    public com.kingdee.eas.tm.im.TaxpayerTypeEnum getTaxPayerType()
    {
        return com.kingdee.eas.tm.im.TaxpayerTypeEnum.getEnum(getInt("taxPayerType"));
    }
    public void setTaxPayerType(com.kingdee.eas.tm.im.TaxpayerTypeEnum item)
    {
		if (item != null) {
        setInt("taxPayerType", item.getValue());
		}
    }
    /**
     * Object:变更管理's 纳税人识别号property 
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
     * Object:变更管理's 开户银行property 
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
     * Object:变更管理's 开户账号property 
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
     * Object:变更管理's 开票电话property 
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
     * Object:变更管理's IRRproperty 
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
     * Object:变更管理's XIRRproperty 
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
     * Object:变更管理's 年利率property 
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
     * Object:变更管理's IRR_eleproperty 
     */
    public java.math.BigDecimal getIRR_ele()
    {
        return getBigDecimal("IRR_ele");
    }
    public void setIRR_ele(java.math.BigDecimal item)
    {
        setBigDecimal("IRR_ele", item);
    }
    /**
     * Object:变更管理's XIRR_eleproperty 
     */
    public java.math.BigDecimal getXIRR_ele()
    {
        return getBigDecimal("XIRR_ele");
    }
    public void setXIRR_ele(java.math.BigDecimal item)
    {
        setBigDecimal("XIRR_ele", item);
    }
    /**
     * Object:变更管理's 调息方式_eleproperty 
     */
    public String getAdjustInterestWay_ele()
    {
        return getString("adjustInterestWay_ele");
    }
    public void setAdjustInterestWay_ele(String item)
    {
        setString("adjustInterestWay_ele", item);
    }
    /**
     * Object:变更管理's 调息时点_eleproperty 
     */
    public String getAdjustInterestTime_ele()
    {
        return getString("adjustInterestTime_ele");
    }
    public void setAdjustInterestTime_ele(String item)
    {
        setString("adjustInterestTime_ele", item);
    }
    /**
     * Object:变更管理's 年利率_eleproperty 
     */
    public java.math.BigDecimal getInterestRate_ele()
    {
        return getBigDecimal("interestRate_ele");
    }
    public void setInterestRate_ele(java.math.BigDecimal item)
    {
        setBigDecimal("interestRate_ele", item);
    }
    /**
     * Object:变更管理's 备份旧合同IDproperty 
     */
    public String getOldId()
    {
        return getString("oldId");
    }
    public void setOldId(String item)
    {
        setString("oldId", item);
    }
    /**
     * Object:变更管理's 新合同IDproperty 
     */
    public String getNewId()
    {
        return getString("newId");
    }
    public void setNewId(String item)
    {
        setString("newId", item);
    }
    /**
     * Object:变更管理's 净融资额property 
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
     * Object:变更管理's 是否需要重算收入分布property 
     */
    public boolean isNeedCalIncome()
    {
        return getBoolean("needCalIncome");
    }
    public void setNeedCalIncome(boolean item)
    {
        setBoolean("needCalIncome", item);
    }
    /**
     * Object:变更管理's 是否起租property 
     */
    public boolean isIsStart()
    {
        return getBoolean("isStart");
    }
    public void setIsStart(boolean item)
    {
        setBoolean("isStart", item);
    }
    /**
     * Object:变更管理's 业务部property 
     */
    public String getBizDepartStr()
    {
        return getString("bizDepartStr");
    }
    public void setBizDepartStr(String item)
    {
        setString("bizDepartStr", item);
    }
    /**
     * Object:变更管理's 部门property 
     */
    public String getDepartStr()
    {
        return getString("departStr");
    }
    public void setDepartStr(String item)
    {
        setString("departStr", item);
    }
    /**
     * Object:变更管理's 业务子部property 
     */
    public String getSubBizDepartStr()
    {
        return getString("subBizDepartStr");
    }
    public void setSubBizDepartStr(String item)
    {
        setString("subBizDepartStr", item);
    }
    /**
     * Object:变更管理's 调息单IDproperty 
     */
    public String getAdjInterestId()
    {
        return getString("adjInterestId");
    }
    public void setAdjInterestId(String item)
    {
        setString("adjInterestId", item);
    }
    /**
     * Object:变更管理's 调税单IDproperty 
     */
    public String getAdjTaxId()
    {
        return getString("adjTaxId");
    }
    public void setAdjTaxId(String item)
    {
        setString("adjTaxId", item);
    }
    /**
     * Object:变更管理's 行业一级分类property 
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
     * Object:变更管理's 行业二级分类property 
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
     * Object:变更管理's 行业三级分类property 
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
     * Object:变更管理's 是否分摊property 
     */
    public boolean isIsShare()
    {
        return getBoolean("isShare");
    }
    public void setIsShare(boolean item)
    {
        setBoolean("isShare", item);
    }
    /**
     * Object:变更管理's 是否手工修改过收入分布property 
     */
    public boolean isIsIncomeEdited()
    {
        return getBoolean("isIncomeEdited");
    }
    public void setIsIncomeEdited(boolean item)
    {
        setBoolean("isIncomeEdited", item);
    }
    /**
     * Object:变更管理's eleasing合同IDproperty 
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
     * Object:变更管理's 项目编码property 
     */
    public String getProjectNumber()
    {
        return getString("projectNumber");
    }
    public void setProjectNumber(String item)
    {
        setString("projectNumber", item);
    }
    /**
     * Object:变更管理's 是否电子发票property 
     */
    public boolean isIsElectronicInvoice()
    {
        return getBoolean("isElectronicInvoice");
    }
    public void setIsElectronicInvoice(boolean item)
    {
        setBoolean("isElectronicInvoice", item);
    }
    /**
     * Object:变更管理's 是否接口导入property 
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
     * Object: 变更管理 's 项目 property 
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
     * Object:变更管理's 承租人property 
     */
    public String getTenantStr()
    {
        return getString("tenantStr");
    }
    public void setTenantStr(String item)
    {
        setString("tenantStr", item);
    }
    /**
     * Object:变更管理's 日志IDproperty 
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
     * Object:变更管理's 是否小薇property 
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
     * Object:变更管理's 接收日期property 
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
     * Object:变更管理's 凭证信息property 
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
     * Object:变更管理's 计息状态property 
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
     * Object:变更管理's 省份property 
     */
    public String getProvince()
    {
        return getString("province");
    }
    public void setProvince(String item)
    {
        setString("province", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("430FDA1C");
    }
}