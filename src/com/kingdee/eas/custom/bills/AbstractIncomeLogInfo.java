package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractIncomeLogInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractIncomeLogInfo()
    {
        this("id");
    }
    protected AbstractIncomeLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收入分布计算日志's 是否生成凭证property 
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
     * Object:收入分布计算日志's 异常信息property 
     */
    public String getExceptionMsg()
    {
        return getString("exceptionMsg");
    }
    public void setExceptionMsg(String item)
    {
        setString("exceptionMsg", item);
    }
    /**
     * Object:收入分布计算日志's 合同IDproperty 
     */
    public String getBizNumberId()
    {
        return getString("bizNumberId");
    }
    public void setBizNumberId(String item)
    {
        setString("bizNumberId", item);
    }
    /**
     * Object:收入分布计算日志's 是否已处理property 
     */
    public boolean isIsNotDispose()
    {
        return getBoolean("isNotDispose");
    }
    public void setIsNotDispose(boolean item)
    {
        setBoolean("isNotDispose", item);
    }
    /**
     * Object:收入分布计算日志's 开始时间property 
     */
    public java.util.Date getBeginDate()
    {
        return getDate("beginDate");
    }
    public void setBeginDate(java.util.Date item)
    {
        setDate("beginDate", item);
    }
    /**
     * Object:收入分布计算日志's 发起来源property 
     */
    public String getSourceInfo()
    {
        return getString("sourceInfo");
    }
    public void setSourceInfo(String item)
    {
        setString("sourceInfo", item);
    }
    /**
     * Object:收入分布计算日志's 是否正在处理property 
     */
    public boolean isIsWorking()
    {
        return getBoolean("isWorking");
    }
    public void setIsWorking(boolean item)
    {
        setBoolean("isWorking", item);
    }
    /**
     * Object:收入分布计算日志's 重算次数property 
     */
    public int getRedoCount()
    {
        return getInt("redoCount");
    }
    public void setRedoCount(int item)
    {
        setInt("redoCount", item);
    }
    /**
     * Object:收入分布计算日志's 合同编码property 
     */
    public String getContractNumber()
    {
        return getString("contractNumber");
    }
    public void setContractNumber(String item)
    {
        setString("contractNumber", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("342CDD14");
    }
}