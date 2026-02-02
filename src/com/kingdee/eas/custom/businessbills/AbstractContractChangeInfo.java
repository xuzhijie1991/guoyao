package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractContractChangeInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractContractChangeInfo()
    {
        this("id");
    }
    protected AbstractContractChangeInfo(String pkField)
    {
        super(pkField);
        put("AssEntrys", new com.kingdee.eas.custom.businessbills.ContractChangeAssEntryCollection());
        put("entrys", new com.kingdee.eas.custom.businessbills.ContractChangeEntryCollection());
    }
    /**
     * Object: 资产变更 's 租金序列变更 property 
     */
    public com.kingdee.eas.custom.businessbills.ContractChangeEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ContractChangeEntryCollection)get("entrys");
    }
    /**
     * Object:资产变更's 是否生成凭证property 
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
     * Object: 资产变更 's 资金计划变更 property 
     */
    public com.kingdee.eas.custom.businessbills.ContractChangeAssEntryCollection getAssEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ContractChangeAssEntryCollection)get("AssEntrys");
    }
    /**
     * Object:资产变更's 变更类型property 
     */
    public String getChangeType()
    {
        return getString("changeType");
    }
    public void setChangeType(String item)
    {
        setString("changeType", item);
    }
    /**
     * Object:资产变更's eleasingIdproperty 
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
     * Object:资产变更's 业务合同号property 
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
     * Object:资产变更's 起租日property 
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
     * Object:资产变更's 到期日property 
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
     * Object:资产变更's 设备款property 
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
     * Object:资产变更's 保证金property 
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
     * Object:资产变更's 首付款property 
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
     * Object:资产变更's 留购价property 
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
     * Object:资产变更's 净融资额property 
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
     * Object:资产变更's 手续费property 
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
     * Object:资产变更's 咨询费property 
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
     * Object:资产变更's 保险费（国药）property 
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
     * Object:资产变更's 保险费（承租人）property 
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
     * Object:资产变更's 返利收入property 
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
     * Object:资产变更's 其他收入property 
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
     * Object:资产变更's 来源系统property 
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
     * Object:资产变更's 租金总额property 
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
     * Object:资产变更's 利息总额property 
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
     * Object:资产变更's 税后利息property 
     */
    public java.math.BigDecimal getNoTaxInterest()
    {
        return getBigDecimal("noTaxInterest");
    }
    public void setNoTaxInterest(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterest", item);
    }
    /**
     * Object: 资产变更 's 租赁类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getTenBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("tenBizType");
    }
    public void setTenBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("tenBizType", item);
    }
    /**
     * Object:资产变更's 其他支出property 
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
     * Object:资产变更's 变更前版本property 
     */
    public String getVersionBefore()
    {
        return getString("versionBefore");
    }
    public void setVersionBefore(String item)
    {
        setString("versionBefore", item);
    }
    /**
     * Object:资产变更's 变更后版本property 
     */
    public String getVersionAfter()
    {
        return getString("versionAfter");
    }
    public void setVersionAfter(String item)
    {
        setString("versionAfter", item);
    }
    /**
     * Object:资产变更's 起租日（前）property 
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
     * Object:资产变更's 到期日（前）property 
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
     * Object: 资产变更 's 业务类型（前） property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getTenBizTypeBefore()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("tenBizTypeBefore");
    }
    public void setTenBizTypeBefore(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("tenBizTypeBefore", item);
    }
    /**
     * Object:资产变更's 设备款（前）property 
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
     * Object:资产变更's 保证金（前）property 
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
     * Object:资产变更's 首付款（前）property 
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
     * Object:资产变更's 留购价（前）property 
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
     * Object:资产变更's 手续费（前）property 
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
     * Object:资产变更's 咨询费（前）property 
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
     * Object:资产变更's 保险费支出（前）property 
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
     * Object:资产变更's 保险费收入（前）property 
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
     * Object:资产变更's 返利收入（前）property 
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
     * Object:资产变更's 其他收入（前）property 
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
     * Object:资产变更's 租金总额（前）property 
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
     * Object:资产变更's 利息总额（前）property 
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
     * Object:资产变更's 税后利息（前）property 
     */
    public java.math.BigDecimal getNoTaxInterestBefore()
    {
        return getBigDecimal("noTaxInterestBefore");
    }
    public void setNoTaxInterestBefore(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterestBefore", item);
    }
    /**
     * Object:资产变更's 其他支出（前）property 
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
     * Object:资产变更's 设备款（后）property 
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
     * Object:资产变更's 租金总额（后）property 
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
     * Object:资产变更's 利息总额（后）property 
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
     * Object:资产变更's 税后利息（后）property 
     */
    public java.math.BigDecimal getNoTaxInterestAfter()
    {
        return getBigDecimal("noTaxInterestAfter");
    }
    public void setNoTaxInterestAfter(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxInterestAfter", item);
    }
    /**
     * Object:资产变更's 保证金（后）property 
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
     * Object:资产变更's 首付款（后）property 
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
     * Object:资产变更's 留购价（后）property 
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
     * Object:资产变更's 手续费（后）property 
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
     * Object:资产变更's 咨询费（后）property 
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
     * Object:资产变更's 返利收入（后）property 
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
     * Object:资产变更's 其他收入（后）property 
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
     * Object:资产变更's 其他支出（后）property 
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
     * Object:资产变更's 保险费收入（后）property 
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
     * Object:资产变更's 保险费支出（后）property 
     */
    public java.math.BigDecimal getInsuranceLessorAfter()
    {
        return getBigDecimal("insuranceLessorAfter");
    }
    public void setInsuranceLessorAfter(java.math.BigDecimal item)
    {
        setBigDecimal("insuranceLessorAfter", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E4FE9E89");
    }
}