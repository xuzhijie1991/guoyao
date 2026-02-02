package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractActProVoucherInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractActProVoucherInfo()
    {
        this("id");
    }
    protected AbstractActProVoucherInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection());
    }
    /**
     * Object: 预制凭证 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.ActProVoucherEntryCollection)get("entrys");
    }
    /**
     * Object:预制凭证's 是否生成凭证property 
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
     * Object: 预制凭证 's 公司名称 property 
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
     * Object: 预制凭证 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenantBizTypeInfo getBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenantBizTypeInfo)get("bizType");
    }
    public void setBizType(com.kingdee.eas.custom.basedata.TenantBizTypeInfo item)
    {
        put("bizType", item);
    }
    /**
     * Object:预制凭证's 事项property 
     */
    public String getEvent()
    {
        return getString("event");
    }
    public void setEvent(String item)
    {
        setString("event", item);
    }
    /**
     * Object:预制凭证's 凭证日期property 
     */
    public java.util.Date getVoucherDate()
    {
        return getDate("voucherDate");
    }
    public void setVoucherDate(java.util.Date item)
    {
        setDate("voucherDate", item);
    }
    /**
     * Object:预制凭证's 凭证状态property 
     */
    public com.kingdee.eas.custom.businessbills.voucherState getVoucherState()
    {
        return com.kingdee.eas.custom.businessbills.voucherState.getEnum(getString("voucherState"));
    }
    public void setVoucherState(com.kingdee.eas.custom.businessbills.voucherState item)
    {
		if (item != null) {
        setString("voucherState", item.getValue());
		}
    }
    /**
     * Object: 预制凭证 's 业务映射类型 property 
     */
    public com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo getPrefabricatedCertMapping()
    {
        return (com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo)get("prefabricatedCertMapping");
    }
    public void setPrefabricatedCertMapping(com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo item)
    {
        put("prefabricatedCertMapping", item);
    }
    /**
     * Object:预制凭证's 是否作废property 
     */
    public boolean isIsDelete()
    {
        return getBoolean("isDelete");
    }
    public void setIsDelete(boolean item)
    {
        setBoolean("isDelete", item);
    }
    /**
     * Object:预制凭证's 制证人property 
     */
    public String getCreatVoucherUserName()
    {
        return getString("creatVoucherUserName");
    }
    public void setCreatVoucherUserName(String item)
    {
        setString("creatVoucherUserName", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E9E7296C");
    }
}