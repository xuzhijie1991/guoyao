package com.kingdee.eas.custom.businessbills.lpr;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractImplementationLPRInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractImplementationLPRInfo()
    {
        this("id");
    }
    protected AbstractImplementationLPRInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.businessbills.lpr.ImplementationLPREntryCollection());
    }
    /**
     * Object: LPR执行情况 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.ImplementationLPREntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.lpr.ImplementationLPREntryCollection)get("entrys");
    }
    /**
     * Object:LPR执行情况's 是否生成凭证property 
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
     * Object:LPR执行情况's 调息流程流水号property 
     */
    public String getFlowUnid()
    {
        return getString("flowUnid");
    }
    public void setFlowUnid(String item)
    {
        setString("flowUnid", item);
    }
    /**
     * Object: LPR执行情况 's 业务合同编号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNumber");
    }
    public void setContractNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNumber", item);
    }
    /**
     * Object:LPR执行情况's 所属批次号property 
     */
    public int getCurrentBatch()
    {
        return getInt("currentBatch");
    }
    public void setCurrentBatch(int item)
    {
        setInt("currentBatch", item);
    }
    /**
     * Object:LPR执行情况's 调整租金数property 
     */
    public java.math.BigDecimal getAdjustRent()
    {
        return getBigDecimal("adjustRent");
    }
    public void setAdjustRent(java.math.BigDecimal item)
    {
        setBigDecimal("adjustRent", item);
    }
    /**
     * Object:LPR执行情况's 调息处理状态property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus getAdjustStatus()
    {
        return com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus.getEnum(getString("adjustStatus"));
    }
    public void setAdjustStatus(com.kingdee.eas.custom.businessbills.lpr.adjustRunStatus item)
    {
		if (item != null) {
        setString("adjustStatus", item.getValue());
		}
    }
    /**
     * Object:LPR执行情况's 调息处理开始时间property 
     */
    public java.util.Date getAdjustStartDate()
    {
        return getDate("adjustStartDate");
    }
    public void setAdjustStartDate(java.util.Date item)
    {
        setDate("adjustStartDate", item);
    }
    /**
     * Object:LPR执行情况's 调息处理结束时间property 
     */
    public java.util.Date getAdjustEndDate()
    {
        return getDate("adjustEndDate");
    }
    public void setAdjustEndDate(java.util.Date item)
    {
        setDate("adjustEndDate", item);
    }
    /**
     * Object:LPR执行情况's 调息处理异常说明property 
     */
    public String getAdjustWrongMsg()
    {
        return getString("adjustWrongMsg");
    }
    public void setAdjustWrongMsg(String item)
    {
        setString("adjustWrongMsg", item);
    }
    /**
     * Object: LPR执行情况 's 调息单 property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo getAdjustBill()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo)get("adjustBill");
    }
    public void setAdjustBill(com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo item)
    {
        put("adjustBill", item);
    }
    /**
     * Object:LPR执行情况's 报文接收开始时间property 
     */
    public java.util.Date getMessageReceiptStartDate()
    {
        return getDate("messageReceiptStartDate");
    }
    public void setMessageReceiptStartDate(java.util.Date item)
    {
        setDate("messageReceiptStartDate", item);
    }
    /**
     * Object:LPR执行情况's 报文接收结束时间property 
     */
    public java.util.Date getMessageReceiptEndDate()
    {
        return getDate("messageReceiptEndDate");
    }
    public void setMessageReceiptEndDate(java.util.Date item)
    {
        setDate("messageReceiptEndDate", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("1BF88055");
    }
}