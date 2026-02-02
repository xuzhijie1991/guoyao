package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCostTypeInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractCostTypeInfo()
    {
        this("id");
    }
    protected AbstractCostTypeInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:费用类型's 付款管理property 
     */
    public boolean isFKGL()
    {
        return getBoolean("FKGL");
    }
    public void setFKGL(boolean item)
    {
        setBoolean("FKGL", item);
    }
    /**
     * Object:费用类型's 收款管理property 
     */
    public boolean isSKGL()
    {
        return getBoolean("SKGL");
    }
    public void setSKGL(boolean item)
    {
        setBoolean("SKGL", item);
    }
    /**
     * Object:费用类型's 预收管理property 
     */
    public boolean isYSGL()
    {
        return getBoolean("YSGL");
    }
    public void setYSGL(boolean item)
    {
        setBoolean("YSGL", item);
    }
    /**
     * Object:费用类型's 租赁合同property 
     */
    public boolean isZLHT()
    {
        return getBoolean("ZLHT");
    }
    public void setZLHT(boolean item)
    {
        setBoolean("ZLHT", item);
    }
    /**
     * Object:费用类型's 收付方向property 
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
     * Object:费用类型's 期初期末property 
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
     * Object: 费用类型 's 金蝶款项类型 property 
     */
    public com.kingdee.eas.custom.basedata.MoneyTypeInfo getMoneyType()
    {
        return (com.kingdee.eas.custom.basedata.MoneyTypeInfo)get("moneyType");
    }
    public void setMoneyType(com.kingdee.eas.custom.basedata.MoneyTypeInfo item)
    {
        put("moneyType", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("1D6BAE0F");
    }
}