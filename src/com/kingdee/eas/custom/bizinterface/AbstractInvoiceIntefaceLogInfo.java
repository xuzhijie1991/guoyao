package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInvoiceIntefaceLogInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInvoiceIntefaceLogInfo()
    {
        this("id");
    }
    protected AbstractInvoiceIntefaceLogInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:发票接口日志's 标题property 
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
     * Object:发票接口日志's 结束时间property 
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
     * Object:发票接口日志's 开始时间property 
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
     * Object:发票接口日志's 状态property 
     */
    public com.kingdee.eas.custom.businessbills.IntefaceStatusEnum getStatusInteface()
    {
        return com.kingdee.eas.custom.businessbills.IntefaceStatusEnum.getEnum(getString("statusInteface"));
    }
    public void setStatusInteface(com.kingdee.eas.custom.businessbills.IntefaceStatusEnum item)
    {
		if (item != null) {
        setString("statusInteface", item.getValue());
		}
    }
    /**
     * Object:发票接口日志's 合同编号property 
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
     * Object:发票接口日志's 流程IDproperty 
     */
    public String getBizId()
    {
        return getString("bizId");
    }
    public void setBizId(String item)
    {
        setString("bizId", item);
    }
    /**
     * Object:发票接口日志's 财务组织property 
     */
    public String getCompany()
    {
        return getString("company");
    }
    public void setCompany(String item)
    {
        setString("company", item);
    }
    /**
     * Object:发票接口日志's 开票类型property 
     */
    public com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum getInvoiceType()
    {
        return com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum.getEnum(getString("invoiceType"));
    }
    public void setInvoiceType(com.kingdee.eas.basedata.master.cssp.PayInvoiceTypeEnum item)
    {
		if (item != null) {
        setString("invoiceType", item.getValue());
		}
    }
    /**
     * Object: 发票接口日志 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.BizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.BizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.BizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object: 发票接口日志 's 款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getCostType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("costType");
    }
    public void setCostType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("costType", item);
    }
    /**
     * Object:发票接口日志's 接口参数property 
     */
    public byte[] getDataParam()
    {
        return (byte[])get("dataParam");
    }
    public void setDataParam(byte[] item)
    {
        put("dataParam", item);
    }
    /**
     * Object:发票接口日志's 接口返回property 
     */
    public byte[] getReturnParam()
    {
        return (byte[])get("returnParam");
    }
    public void setReturnParam(byte[] item)
    {
        put("returnParam", item);
    }
    /**
     * Object:发票接口日志's 业务日期property 
     */
    public java.util.Date getBizDate()
    {
        return getDate("bizDate");
    }
    public void setBizDate(java.util.Date item)
    {
        setDate("bizDate", item);
    }
    /**
     * Object:发票接口日志's 执行人property 
     */
    public String getRunPerson()
    {
        return getString("runPerson");
    }
    public void setRunPerson(String item)
    {
        setString("runPerson", item);
    }
    /**
     * Object:发票接口日志's eleasing交易码property 
     */
    public String getEleasingCode()
    {
        return getString("eleasingCode");
    }
    public void setEleasingCode(String item)
    {
        setString("eleasingCode", item);
    }
    /**
     * Object:发票接口日志's 是否手工执行property 
     */
    public boolean isIsPersonalRun()
    {
        return getBoolean("isPersonalRun");
    }
    public void setIsPersonalRun(boolean item)
    {
        setBoolean("isPersonalRun", item);
    }
    /**
     * Object: 发票接口日志 's 业务系统 property 
     */
    public com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo getBizSys()
    {
        return (com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo)get("bizSys");
    }
    public void setBizSys(com.kingdee.eas.custom.gl.bizupdate.basedata.SourceSysInfo item)
    {
        put("bizSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("15A686A1");
    }
}