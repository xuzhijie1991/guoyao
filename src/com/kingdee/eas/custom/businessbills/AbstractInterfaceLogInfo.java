package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterfaceLogInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractInterfaceLogInfo()
    {
        this("id");
    }
    protected AbstractInterfaceLogInfo(String pkField)
    {
        super(pkField);
        put("Entry", new com.kingdee.eas.custom.businessbills.InterfaceLogEntryCollection());
    }
    /**
     * Object:接口日志's 业务类型property 
     */
    public String getBizType()
    {
        return getString("bizType");
    }
    public void setBizType(String item)
    {
        setString("bizType", item);
    }
    /**
     * Object:接口日志's 单据类型property 
     */
    public String getBillType()
    {
        return getString("billType");
    }
    public void setBillType(String item)
    {
        setString("billType", item);
    }
    /**
     * Object:接口日志's 错误类型property 
     */
    public String getErrorType()
    {
        return getString("errorType");
    }
    public void setErrorType(String item)
    {
        setString("errorType", item);
    }
    /**
     * Object:接口日志's 是否成功property 
     */
    public boolean isIsSuccess()
    {
        return getBoolean("isSuccess");
    }
    public void setIsSuccess(boolean item)
    {
        setBoolean("isSuccess", item);
    }
    /**
     * Object:接口日志's 是否部分成功property 
     */
    public boolean isIsPartSuccess()
    {
        return getBoolean("isPartSuccess");
    }
    public void setIsPartSuccess(boolean item)
    {
        setBoolean("isPartSuccess", item);
    }
    /**
     * Object:接口日志's 调用jsonproperty 
     */
    public String getJson()
    {
        return getString("json");
    }
    public void setJson(String item)
    {
        setString("json", item);
    }
    /**
     * Object:接口日志's 错误信息property 
     */
    public String getErrorReason()
    {
        return getString("errorReason");
    }
    public void setErrorReason(String item)
    {
        setString("errorReason", item);
    }
    /**
     * Object:接口日志's 是否IT调试property 
     */
    public boolean isIsTest()
    {
        return getBoolean("isTest");
    }
    public void setIsTest(boolean item)
    {
        setBoolean("isTest", item);
    }
    /**
     * Object:接口日志's jsonFileproperty 
     */
    public byte[] getJsonFile()
    {
        return (byte[])get("jsonFile");
    }
    public void setJsonFile(byte[] item)
    {
        put("jsonFile", item);
    }
    /**
     * Object:接口日志's reasonFileproperty 
     */
    public byte[] getReasonFile()
    {
        return (byte[])get("reasonFile");
    }
    public void setReasonFile(byte[] item)
    {
        put("reasonFile", item);
    }
    /**
     * Object:接口日志's 已重新执行property 
     */
    public boolean isIsRedo()
    {
        return getBoolean("isRedo");
    }
    public void setIsRedo(boolean item)
    {
        setBoolean("isRedo", item);
    }
    /**
     * Object:接口日志's 业务类型property 
     */
    public com.kingdee.eas.custom.businessbills.interfaceType getBizTypeEnum()
    {
        return com.kingdee.eas.custom.businessbills.interfaceType.getEnum(getString("bizTypeEnum"));
    }
    public void setBizTypeEnum(com.kingdee.eas.custom.businessbills.interfaceType item)
    {
		if (item != null) {
        setString("bizTypeEnum", item.getValue());
		}
    }
    /**
     * Object:接口日志's 是否展示错误property 
     */
    public boolean isIsShowError()
    {
        return getBoolean("isShowError");
    }
    public void setIsShowError(boolean item)
    {
        setBoolean("isShowError", item);
    }
    /**
     * Object: 接口日志 's 解析明细 property 
     */
    public com.kingdee.eas.custom.businessbills.InterfaceLogEntryCollection getEntry()
    {
        return (com.kingdee.eas.custom.businessbills.InterfaceLogEntryCollection)get("Entry");
    }
    /**
     * Object:接口日志's 调用方IPproperty 
     */
    public String getIp()
    {
        return getString("ip");
    }
    public void setIp(String item)
    {
        setString("ip", item);
    }
    /**
     * Object:接口日志's 接收日期property 
     */
    public java.util.Date getRevDate()
    {
        return getDate("revDate");
    }
    public void setRevDate(java.util.Date item)
    {
        setDate("revDate", item);
    }
    /**
     * Object:接口日志's eleasing交易码property 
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
     * Object:接口日志's 主日志编码property 
     */
    public String getMainNumber()
    {
        return getString("mainNumber");
    }
    public void setMainNumber(String item)
    {
        setString("mainNumber", item);
    }
    /**
     * Object:接口日志's 是否子日志property 
     */
    public boolean isIsSub()
    {
        return getBoolean("isSub");
    }
    public void setIsSub(boolean item)
    {
        setBoolean("isSub", item);
    }
    /**
     * Object: 接口日志 's 业务系统 property 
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
        return new BOSObjectType("A76D4832");
    }
}