package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReceptManageInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractReceptManageInfo()
    {
        this("id");
    }
    protected AbstractReceptManageInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:收据管理's 是否生成凭证property 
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
     * Object:收据管理's 业务合同号property 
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
     * Object: 收据管理 's 收付对象 property 
     */
    public com.kingdee.eas.basedata.master.cssp.CustomerInfo getRevObject()
    {
        return (com.kingdee.eas.basedata.master.cssp.CustomerInfo)get("revObject");
    }
    public void setRevObject(com.kingdee.eas.basedata.master.cssp.CustomerInfo item)
    {
        put("revObject", item);
    }
    /**
     * Object:收据管理's 收入类型property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getRevType()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("revType"));
    }
    public void setRevType(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("revType", item.getValue());
		}
    }
    /**
     * Object:收据管理's 银行账号property 
     */
    public String getBankAccount()
    {
        return getString("bankAccount");
    }
    public void setBankAccount(String item)
    {
        setString("bankAccount", item);
    }
    /**
     * Object:收据管理's 期次property 
     */
    public String getIssue()
    {
        return getString("issue");
    }
    public void setIssue(String item)
    {
        setString("issue", item);
    }
    /**
     * Object:收据管理's 纳税人识别号property 
     */
    public String getTaxNumber()
    {
        return getString("taxNumber");
    }
    public void setTaxNumber(String item)
    {
        setString("taxNumber", item);
    }
    /**
     * Object:收据管理's eleasing计划IDproperty 
     */
    public String getEleasingID()
    {
        return getString("eleasingID");
    }
    public void setEleasingID(String item)
    {
        setString("eleasingID", item);
    }
    /**
     * Object: 收据管理 's 业务类型 property 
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
     * Object:收据管理's 收据金额property 
     */
    public java.math.BigDecimal getRevAmount()
    {
        return getBigDecimal("revAmount");
    }
    public void setRevAmount(java.math.BigDecimal item)
    {
        setBigDecimal("revAmount", item);
    }
    /**
     * Object:收据管理's 地址property 
     */
    public String getAddress()
    {
        return getString("address");
    }
    public void setAddress(String item)
    {
        setString("address", item);
    }
    /**
     * Object:收据管理's 来源系统property 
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
        return new BOSObjectType("6A5D7A45");
    }
}