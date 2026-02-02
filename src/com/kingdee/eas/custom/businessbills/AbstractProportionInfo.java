package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractProportionInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractProportionInfo()
    {
        this("id");
    }
    protected AbstractProportionInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.businessbills.ProportionEntryCollection());
    }
    /**
     * Object: 拨备计提 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.ProportionEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ProportionEntryCollection)get("entrys");
    }
    /**
     * Object: 拨备计提 's 期间 property 
     */
    public com.kingdee.eas.basedata.assistant.PeriodInfo getPeriod()
    {
        return (com.kingdee.eas.basedata.assistant.PeriodInfo)get("period");
    }
    public void setPeriod(com.kingdee.eas.basedata.assistant.PeriodInfo item)
    {
        put("period", item);
    }
    /**
     * Object:拨备计提's 状态property 
     */
    public com.kingdee.eas.hr.compensation.BillStateEnum getState()
    {
        return com.kingdee.eas.hr.compensation.BillStateEnum.getEnum(getString("state"));
    }
    public void setState(com.kingdee.eas.hr.compensation.BillStateEnum item)
    {
		if (item != null) {
        setString("state", item.getValue());
		}
    }
    /**
     * Object:拨备计提's 预制凭证号property 
     */
    public String getPreVoucherNum()
    {
        return getString("preVoucherNum");
    }
    public void setPreVoucherNum(String item)
    {
        setString("preVoucherNum", item);
    }
    /**
     * Object:拨备计提's 正式凭证号property 
     */
    public String getOffVoucherNum()
    {
        return getString("offVoucherNum");
    }
    public void setOffVoucherNum(String item)
    {
        setString("offVoucherNum", item);
    }
    /**
     * Object:拨备计提's 业务类型property 
     */
    public com.kingdee.eas.custom.businessbills.businessType getBizType()
    {
        return com.kingdee.eas.custom.businessbills.businessType.getEnum(getString("bizType"));
    }
    public void setBizType(com.kingdee.eas.custom.businessbills.businessType item)
    {
		if (item != null) {
        setString("bizType", item.getValue());
		}
    }
    /**
     * Object: 拨备计提 's 所属公司 property 
     */
    public com.kingdee.eas.basedata.org.CompanyOrgUnitInfo getCompany()
    {
        return (com.kingdee.eas.basedata.org.CompanyOrgUnitInfo)get("company");
    }
    public void setCompany(com.kingdee.eas.basedata.org.CompanyOrgUnitInfo item)
    {
        put("company", item);
    }
    /**
     * Object: 拨备计提 's 更新人 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getUpdater()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("updater");
    }
    public void setUpdater(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("updater", item);
    }
    /**
     * Object:拨备计提's 来源系统property 
     */
    public String getSourceSys()
    {
        return getString("sourceSys");
    }
    public void setSourceSys(String item)
    {
        setString("sourceSys", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("4371D341");
    }
}