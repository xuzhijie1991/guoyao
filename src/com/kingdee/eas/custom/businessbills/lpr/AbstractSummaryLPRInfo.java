package com.kingdee.eas.custom.businessbills.lpr;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractSummaryLPRInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractSummaryLPRInfo()
    {
        this("id");
    }
    protected AbstractSummaryLPRInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:LPR调息汇总's 是否生成凭证property 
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
     * Object:LPR调息汇总's 调息流程流水号property 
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
     * Object:LPR调息汇总's 总批次数property 
     */
    public int getAllBatch()
    {
        return getInt("allBatch");
    }
    public void setAllBatch(int item)
    {
        setInt("allBatch", item);
    }
    /**
     * Object:LPR调息汇总's 本批次号property 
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
     * Object:LPR调息汇总's 总合同数property 
     */
    public int getAllContractCount()
    {
        return getInt("allContractCount");
    }
    public void setAllContractCount(int item)
    {
        setInt("allContractCount", item);
    }
    /**
     * Object:LPR调息汇总's 总本金数property 
     */
    public java.math.BigDecimal getAllCorpus()
    {
        return getBigDecimal("allCorpus");
    }
    public void setAllCorpus(java.math.BigDecimal item)
    {
        setBigDecimal("allCorpus", item);
    }
    /**
     * Object:LPR调息汇总's 总利息数property 
     */
    public java.math.BigDecimal getAllInterest()
    {
        return getBigDecimal("allInterest");
    }
    public void setAllInterest(java.math.BigDecimal item)
    {
        setBigDecimal("allInterest", item);
    }
    /**
     * Object:LPR调息汇总's 总租金数property 
     */
    public java.math.BigDecimal getAllRent()
    {
        return getBigDecimal("allRent");
    }
    public void setAllRent(java.math.BigDecimal item)
    {
        setBigDecimal("allRent", item);
    }
    /**
     * Object:LPR调息汇总's 本批次合同数property 
     */
    public int getCurrentContractCount()
    {
        return getInt("currentContractCount");
    }
    public void setCurrentContractCount(int item)
    {
        setInt("currentContractCount", item);
    }
    /**
     * Object:LPR调息汇总's 本批次本金数property 
     */
    public java.math.BigDecimal getCurrentCorpus()
    {
        return getBigDecimal("currentCorpus");
    }
    public void setCurrentCorpus(java.math.BigDecimal item)
    {
        setBigDecimal("currentCorpus", item);
    }
    /**
     * Object:LPR调息汇总's 本批次利息数property 
     */
    public java.math.BigDecimal getCurrentInterest()
    {
        return getBigDecimal("currentInterest");
    }
    public void setCurrentInterest(java.math.BigDecimal item)
    {
        setBigDecimal("currentInterest", item);
    }
    /**
     * Object:LPR调息汇总's 本批次租金数property 
     */
    public java.math.BigDecimal getCurrentRent()
    {
        return getBigDecimal("currentRent");
    }
    public void setCurrentRent(java.math.BigDecimal item)
    {
        setBigDecimal("currentRent", item);
    }
    /**
     * Object:LPR调息汇总's 接收时间property 
     */
    public java.util.Date getReceiveTime()
    {
        return getDate("receiveTime");
    }
    public void setReceiveTime(java.util.Date item)
    {
        setDate("receiveTime", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("AA7EF20F");
    }
}