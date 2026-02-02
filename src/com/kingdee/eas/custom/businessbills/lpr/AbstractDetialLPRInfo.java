package com.kingdee.eas.custom.businessbills.lpr;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDetialLPRInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractDetialLPRInfo()
    {
        this("id");
    }
    protected AbstractDetialLPRInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection());
    }
    /**
     * Object:LPR调息明细's 是否生成凭证property 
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
     * Object: LPR调息明细 's 租金信息 property 
     */
    public com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.businessbills.lpr.DetialLPREntryCollection)get("Entry");
    }
    /**
     * Object:LPR调息明细's 调息流程流水号property 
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
     * Object:LPR调息明细's 本批次号property 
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
     * Object: LPR调息明细 's 业务合同编号 property 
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
     * Object:LPR调息明细's 项目名称property 
     */
    public String getContractProjectName()
    {
        return getString("contractProjectName");
    }
    public void setContractProjectName(String item)
    {
        setString("contractProjectName", item);
    }
    /**
     * Object:LPR调息明细's 客户名称property 
     */
    public String getContractCustomeName()
    {
        return getString("contractCustomeName");
    }
    public void setContractCustomeName(String item)
    {
        setString("contractCustomeName", item);
    }
    /**
     * Object:LPR调息明细's 总批次数property 
     */
    public String getTotalBatch()
    {
        return getString("totalBatch");
    }
    public void setTotalBatch(String item)
    {
        setString("totalBatch", item);
    }
    /**
     * Object: LPR调息明细 's 调息单 property 
     */
    public com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo getAdjustBill()
    {
        return (com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo)get("adjustBill");
    }
    public void setAdjustBill(com.kingdee.eas.custom.businessbills.AdjustInterestMatterInfo item)
    {
        put("adjustBill", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F88CED46");
    }
}