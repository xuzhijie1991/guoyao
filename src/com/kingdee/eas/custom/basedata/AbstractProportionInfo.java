package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractProportionInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractProportionInfo()
    {
        this("id");
    }
    protected AbstractProportionInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分成比例 's 业务合同号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getBizNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("bizNumber");
    }
    public void setBizNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("bizNumber", item);
    }
    /**
     * Object:分成比例's 部门property 
     */
    public String getDepartment()
    {
        return getString("department");
    }
    public void setDepartment(String item)
    {
        setString("department", item);
    }
    /**
     * Object:分成比例's 分成比例property 
     */
    public java.math.BigDecimal getRatio()
    {
        return getBigDecimal("ratio");
    }
    public void setRatio(java.math.BigDecimal item)
    {
        setBigDecimal("ratio", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5054F402");
    }
}