package com.kingdee.eas.custom.budgetmanaement.basicdata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractShareProportionInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractShareProportionInfo()
    {
        this("id");
    }
    protected AbstractShareProportionInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分成比例 's 合同号 property 
     */
    public com.kingdee.eas.custom.businessbills.TenantContractInfo getContractNumber()
    {
        return (com.kingdee.eas.custom.businessbills.TenantContractInfo)get("contractNumber");
    }
    public void setContractNumber(com.kingdee.eas.custom.businessbills.TenantContractInfo item)
    {
        put("contractNumber", item);
    }
    /**
     * Object:分成比例's 分成比例property 
     */
    public java.math.BigDecimal getSharePropo()
    {
        return getBigDecimal("sharePropo");
    }
    public void setSharePropo(java.math.BigDecimal item)
    {
        setBigDecimal("sharePropo", item);
    }
    /**
     * Object: 分成比例 's 部门 property 
     */
    public com.kingdee.eas.custom.basedata.DepartmentInfo getDep()
    {
        return (com.kingdee.eas.custom.basedata.DepartmentInfo)get("dep");
    }
    public void setDep(com.kingdee.eas.custom.basedata.DepartmentInfo item)
    {
        put("dep", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("763298E7");
    }
}