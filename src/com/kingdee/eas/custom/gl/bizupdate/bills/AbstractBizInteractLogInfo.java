package com.kingdee.eas.custom.gl.bizupdate.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizInteractLogInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractBizInteractLogInfo()
    {
        this("id");
    }
    protected AbstractBizInteractLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:业务系统交互记录's 是否生成凭证property 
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
     * Object: 业务系统交互记录 's 业务系统 property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo getBizSys()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo)get("bizSys");
    }
    public void setBizSys(com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo item)
    {
        put("bizSys", item);
    }
    /**
     * Object: 业务系统交互记录 's 业务方法 property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodInfo getBizMethod()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodInfo)get("bizMethod");
    }
    public void setBizMethod(com.kingdee.eas.custom.gl.bizupdate.basedata.BizMethodInfo item)
    {
        put("bizMethod", item);
    }
    /**
     * Object:业务系统交互记录's 交易码property 
     */
    public String getTransacteNum()
    {
        return getString("transacteNum");
    }
    public void setTransacteNum(String item)
    {
        setString("transacteNum", item);
    }
    /**
     * Object:业务系统交互记录's 结束时间property 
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
     * Object:业务系统交互记录's 开始时间property 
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
     * Object:业务系统交互记录's 是否手工执行property 
     */
    public boolean isManual()
    {
        return getBoolean("manual");
    }
    public void setManual(boolean item)
    {
        setBoolean("manual", item);
    }
    /**
     * Object:业务系统交互记录's 手工执行时间property 
     */
    public java.util.Date getManualDate()
    {
        return getDate("manualDate");
    }
    public void setManualDate(java.util.Date item)
    {
        setDate("manualDate", item);
    }
    /**
     * Object: 业务系统交互记录 's 手工执行用户 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getManualUser()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("manualUser");
    }
    public void setManualUser(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("manualUser", item);
    }
    /**
     * Object:业务系统交互记录's 处理结果property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum getState()
    {
        return com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum.getEnum(getString("state"));
    }
    public void setState(com.kingdee.eas.custom.gl.bizupdate.bills.app.StateEnum item)
    {
		if (item != null) {
        setString("state", item.getValue());
		}
    }
    /**
     * Object:业务系统交互记录's 响应报文property 
     */
    public byte[] getResponse()
    {
        return (byte[])get("response");
    }
    public void setResponse(byte[] item)
    {
        put("response", item);
    }
    /**
     * Object:业务系统交互记录's 节点property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.bills.app.BizWFStateEnum getWfState()
    {
        return com.kingdee.eas.custom.gl.bizupdate.bills.app.BizWFStateEnum.getEnum(getString("wfState"));
    }
    public void setWfState(com.kingdee.eas.custom.gl.bizupdate.bills.app.BizWFStateEnum item)
    {
		if (item != null) {
        setString("wfState", item.getValue());
		}
    }
    /**
     * Object:业务系统交互记录's 请求报文property 
     */
    public byte[] getRequest()
    {
        return (byte[])get("request");
    }
    public void setRequest(byte[] item)
    {
        put("request", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("435F184D");
    }
}