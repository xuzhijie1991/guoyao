package com.kingdee.eas.custom.bizinterface;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBizInterfaceConfigInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractBizInterfaceConfigInfo()
    {
        this("id");
    }
    protected AbstractBizInterfaceConfigInfo(String pkField)
    {
        super(pkField);
        put("Entry4UserFilter", new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterCollection());
        put("Entry4Filter", new com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection());
    }
    /**
     * Object:业务接口配置's 接口名称property 
     */
    public String getInterfaceName()
    {
        return getString("interfaceName");
    }
    public void setInterfaceName(String item)
    {
        setString("interfaceName", item);
    }
    /**
     * Object:业务接口配置's 接口类型property 
     */
    public com.kingdee.eas.custom.businessbills.InterfaceTypeEnum getInterfaceType()
    {
        return com.kingdee.eas.custom.businessbills.InterfaceTypeEnum.getEnum(getString("interfaceType"));
    }
    public void setInterfaceType(com.kingdee.eas.custom.businessbills.InterfaceTypeEnum item)
    {
		if (item != null) {
        setString("interfaceType", item.getValue());
		}
    }
    /**
     * Object:业务接口配置's 是否开启property 
     */
    public boolean isInterfaceStatus()
    {
        return getBoolean("interfaceStatus");
    }
    public void setInterfaceStatus(boolean item)
    {
        setBoolean("interfaceStatus", item);
    }
    /**
     * Object:业务接口配置's 是否加密property 
     */
    public boolean isInterfaceEncryption()
    {
        return getBoolean("interfaceEncryption");
    }
    public void setInterfaceEncryption(boolean item)
    {
        setBoolean("interfaceEncryption", item);
    }
    /**
     * Object: 业务接口配置 's 过滤条件 property 
     */
    public com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection getEntry4Filter()
    {
        return (com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4FilterCollection)get("Entry4Filter");
    }
    /**
     * Object:业务接口配置's 接口编码property 
     */
    public String getInterfaceNumber()
    {
        return getString("interfaceNumber");
    }
    public void setInterfaceNumber(String item)
    {
        setString("interfaceNumber", item);
    }
    /**
     * Object:业务接口配置's 密钥property 
     */
    public String getEncryptRole()
    {
        return getString("encryptRole");
    }
    public void setEncryptRole(String item)
    {
        setString("encryptRole", item);
    }
    /**
     * Object:业务接口配置's 报文保存路径property 
     */
    public String getSavePath()
    {
        return getString("savePath");
    }
    public void setSavePath(String item)
    {
        setString("savePath", item);
    }
    /**
     * Object:业务接口配置's 报文统一编码property 
     */
    public com.kingdee.eas.custom.businessbills.StringCodeEnum getMassageCode()
    {
        return com.kingdee.eas.custom.businessbills.StringCodeEnum.getEnum(getString("massageCode"));
    }
    public void setMassageCode(com.kingdee.eas.custom.businessbills.StringCodeEnum item)
    {
		if (item != null) {
        setString("massageCode", item.getValue());
		}
    }
    /**
     * Object: 业务接口配置 's 可访问用户 property 
     */
    public com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterCollection getEntry4UserFilter()
    {
        return (com.kingdee.eas.custom.bizinterface.BizInterfaceConfigEntry4UserFilterCollection)get("Entry4UserFilter");
    }
    /**
     * Object:业务接口配置's 新版本开票property 
     */
    public boolean isIsNewInvoice()
    {
        return getBoolean("isNewInvoice");
    }
    public void setIsNewInvoice(boolean item)
    {
        setBoolean("isNewInvoice", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("902A87C5");
    }
}