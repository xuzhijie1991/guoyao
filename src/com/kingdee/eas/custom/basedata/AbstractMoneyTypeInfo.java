package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractMoneyTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractMoneyTypeInfo()
    {
        this("id");
    }
    protected AbstractMoneyTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:款项类型's 期初期末property 
     */
    public com.kingdee.eas.custom.businessbills.beforeOrAfterEnum getBeforeOrAfter()
    {
        return com.kingdee.eas.custom.businessbills.beforeOrAfterEnum.getEnum(getString("beforeOrAfter"));
    }
    public void setBeforeOrAfter(com.kingdee.eas.custom.businessbills.beforeOrAfterEnum item)
    {
		if (item != null) {
        setString("beforeOrAfter", item.getValue());
		}
    }
    /**
     * Object:款项类型's 收付方向property 
     */
    public com.kingdee.eas.custom.businessbills.RevDirectionEnum getPayWay()
    {
        return com.kingdee.eas.custom.businessbills.RevDirectionEnum.getEnum(getString("payWay"));
    }
    public void setPayWay(com.kingdee.eas.custom.businessbills.RevDirectionEnum item)
    {
		if (item != null) {
        setString("payWay", item.getValue());
		}
    }
    /**
     * Object: 款项类型 's 金蝶款项类型 property 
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
     * Object:款项类型's 编码property 
     */
    public String getEasNumber()
    {
        return getString("easNumber");
    }
    public void setEasNumber(String item)
    {
        setString("easNumber", item);
    }
    /**
     * Object:款项类型's 名称property 
     */
    public String getEasName()
    {
        return getString("easName");
    }
    public void setEasName(String item)
    {
        setString("easName", item);
    }
    /**
     * Object:款项类型's 租赁合同property 
     */
    public boolean isIsContract()
    {
        return getBoolean("isContract");
    }
    public void setIsContract(boolean item)
    {
        setBoolean("isContract", item);
    }
    /**
     * Object:款项类型's 收款管理property 
     */
    public boolean isIsRev()
    {
        return getBoolean("isRev");
    }
    public void setIsRev(boolean item)
    {
        setBoolean("isRev", item);
    }
    /**
     * Object:款项类型's 付款管理property 
     */
    public boolean isIsPay()
    {
        return getBoolean("isPay");
    }
    public void setIsPay(boolean item)
    {
        setBoolean("isPay", item);
    }
    /**
     * Object:款项类型's 预收管理property 
     */
    public boolean isIsPre()
    {
        return getBoolean("isPre");
    }
    public void setIsPre(boolean item)
    {
        setBoolean("isPre", item);
    }
    /**
     * Object:款项类型's 收付方向property 
     */
    public String getPayWayStr()
    {
        return getString("payWayStr");
    }
    public void setPayWayStr(String item)
    {
        setString("payWayStr", item);
    }
    /**
     * Object:款项类型's 收入分布现金流property 
     */
    public String getRevCash()
    {
        return getString("revCash");
    }
    public void setRevCash(String item)
    {
        setString("revCash", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("3A9747B2");
    }
}