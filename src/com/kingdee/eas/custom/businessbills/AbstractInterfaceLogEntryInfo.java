package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractInterfaceLogEntryInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractInterfaceLogEntryInfo()
    {
        this("id");
    }
    protected AbstractInterfaceLogEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 解析明细 's null property 
     */
    public com.kingdee.eas.custom.businessbills.InterfaceLogInfo getParent()
    {
        return (com.kingdee.eas.custom.businessbills.InterfaceLogInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.businessbills.InterfaceLogInfo item)
    {
        put("parent", item);
    }
    /**
     * Object:解析明细's 时间property 
     */
    public java.util.Date getDate()
    {
        return getDate("date");
    }
    public void setDate(java.util.Date item)
    {
        setDate("date", item);
    }
    /**
     * Object:解析明细's 业务事件property 
     */
    public String getBizEvent()
    {
        return getString("bizEvent");
    }
    public void setBizEvent(String item)
    {
        setString("bizEvent", item);
    }
    /**
     * Object:解析明细's 财务事件property 
     */
    public String getFiEvent()
    {
        return getString("fiEvent");
    }
    public void setFiEvent(String item)
    {
        setString("fiEvent", item);
    }
    /**
     * Object:解析明细's 业务合同编号property 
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
     * Object:解析明细's 客户property 
     */
    public String getCustomer()
    {
        return getString("customer");
    }
    public void setCustomer(String item)
    {
        setString("customer", item);
    }
    /**
     * Object:解析明细's 款项类型property 
     */
    public String getCostType()
    {
        return getString("costType");
    }
    public void setCostType(String item)
    {
        setString("costType", item);
    }
    /**
     * Object:解析明细's 金额property 
     */
    public java.math.BigDecimal getAmount()
    {
        return getBigDecimal("amount");
    }
    public void setAmount(java.math.BigDecimal item)
    {
        setBigDecimal("amount", item);
    }
    /**
     * Object:解析明细's 备注property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
    }
    /**
     * Object:解析明细's 备用字段1property 
     */
    public String getSpare1()
    {
        return getString("spare1");
    }
    public void setSpare1(String item)
    {
        setString("spare1", item);
    }
    /**
     * Object:解析明细's 业务场景property 
     */
    public com.kingdee.eas.custom.businessbills.BusinessScenariosEnum getBusinessScenario()
    {
        return com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.getEnum(getString("businessScenario"));
    }
    public void setBusinessScenario(com.kingdee.eas.custom.businessbills.BusinessScenariosEnum item)
    {
		if (item != null) {
        setString("businessScenario", item.getValue());
		}
    }
    /**
     * Object:解析明细's 调用接口property 
     */
    public com.kingdee.eas.custom.businessbills.interfaceType getInterfaceType()
    {
        return com.kingdee.eas.custom.businessbills.interfaceType.getEnum(getString("interfaceType"));
    }
    public void setInterfaceType(com.kingdee.eas.custom.businessbills.interfaceType item)
    {
		if (item != null) {
        setString("interfaceType", item.getValue());
		}
    }
    /**
     * Object:解析明细's 网银流水号property 
     */
    public String getBankCash()
    {
        return getString("bankCash");
    }
    public void setBankCash(String item)
    {
        setString("bankCash", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2AF21F60");
    }
}