package com.kingdee.eas.custom.budgetmanaement.reportlog;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBudgetRunLogInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractBudgetRunLogInfo()
    {
        this("id");
    }
    protected AbstractBudgetRunLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:预算报表相关执行日志's 标题property 
     */
    public String getLogTitle()
    {
        return getString("logTitle");
    }
    public void setLogTitle(String item)
    {
        setString("logTitle", item);
    }
    /**
     * Object:预算报表相关执行日志's 操作类型property 
     */
    public com.kingdee.eas.custom.businessbills.budgetLogRunTypeEnum getLogRunType()
    {
        return com.kingdee.eas.custom.businessbills.budgetLogRunTypeEnum.getEnum(getString("logRunType"));
    }
    public void setLogRunType(com.kingdee.eas.custom.businessbills.budgetLogRunTypeEnum item)
    {
		if (item != null) {
        setString("logRunType", item.getValue());
		}
    }
    /**
     * Object:预算报表相关执行日志's 操作开始时间property 
     */
    public java.sql.Time getLogRunStartTime()
    {
        return getTime("logRunStartTime");
    }
    public void setLogRunStartTime(java.sql.Time item)
    {
        setTime("logRunStartTime", item);
    }
    /**
     * Object:预算报表相关执行日志's 操作结束时间property 
     */
    public java.sql.Time getLogRunEndTime()
    {
        return getTime("logRunEndTime");
    }
    public void setLogRunEndTime(java.sql.Time item)
    {
        setTime("logRunEndTime", item);
    }
    /**
     * Object:预算报表相关执行日志's 执行结果property 
     */
    public com.kingdee.eas.custom.businessbills.budgetRunResultEnum getLogRunResult()
    {
        return com.kingdee.eas.custom.businessbills.budgetRunResultEnum.getEnum(getString("logRunResult"));
    }
    public void setLogRunResult(com.kingdee.eas.custom.businessbills.budgetRunResultEnum item)
    {
		if (item != null) {
        setString("logRunResult", item.getValue());
		}
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("26AFFE58");
    }
}