package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInvoiceMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractInvoiceMappingInfo()
    {
        this("id");
    }
    protected AbstractInvoiceMappingInfo(String pkField)
    {
        super(pkField);
        put("MoreInvoiceEntry", new com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection());
    }
    /**
     * Object:税务数据映射's 开票任务IDproperty 
     */
    public String getInvoiceTaskId()
    {
        return getString("InvoiceTaskId");
    }
    public void setInvoiceTaskId(String item)
    {
        setString("InvoiceTaskId", item);
    }
    /**
     * Object:税务数据映射's 开票任务种类property 
     */
    public String getInvoiceType()
    {
        return getString("InvoiceType");
    }
    public void setInvoiceType(String item)
    {
        setString("InvoiceType", item);
    }
    /**
     * Object:税务数据映射's 当前处理状态property 
     */
    public com.kingdee.eas.custom.businessbills.InvoiceTypeEnum getCurrentStatus()
    {
        return com.kingdee.eas.custom.businessbills.InvoiceTypeEnum.getEnum(getString("currentStatus"));
    }
    public void setCurrentStatus(com.kingdee.eas.custom.businessbills.InvoiceTypeEnum item)
    {
		if (item != null) {
        setString("currentStatus", item.getValue());
		}
    }
    /**
     * Object: 税务数据映射 's 开票任务限额拆分 property 
     */
    public com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection getMoreInvoiceEntry()
    {
        return (com.kingdee.eas.custom.bizinterface.InvoiceMappingMoreInvoiceEntryCollection)get("MoreInvoiceEntry");
    }
    /**
     * Object: 税务数据映射 's 业务系统 property 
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
     * Object:税务数据映射's 交易码property 
     */
    public String getTransNo()
    {
        return getString("transNo");
    }
    public void setTransNo(String item)
    {
        setString("transNo", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("F0AB5EDE");
    }
}