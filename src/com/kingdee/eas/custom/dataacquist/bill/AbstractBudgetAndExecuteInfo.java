package com.kingdee.eas.custom.dataacquist.bill;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBudgetAndExecuteInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractBudgetAndExecuteInfo()
    {
        this("id");
    }
    protected AbstractBudgetAndExecuteInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryCollection());
        put("ExcuteEntrys", new com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryCollection());
    }
    /**
     * Object: 项目预算执行情况表单 's 预算情况 property 
     */
    public com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteEntryCollection)get("entrys");
    }
    /**
     * Object:项目预算执行情况表单's 是否生成凭证property 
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
     * Object: 项目预算执行情况表单 's 执行情况 property 
     */
    public com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryCollection getExcuteEntrys()
    {
        return (com.kingdee.eas.custom.dataacquist.bill.BudgetAndExecuteExcuteEntryCollection)get("ExcuteEntrys");
    }
    /**
     * Object: 项目预算执行情况表单 's 医院 property 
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
     * Object:项目预算执行情况表单's 项目编码property 
     */
    public String getProjectNum()
    {
        return getString("projectNum");
    }
    public void setProjectNum(String item)
    {
        setString("projectNum", item);
    }
    /**
     * Object:项目预算执行情况表单's 项目名称property 
     */
    public String getProjectName()
    {
        return getString("projectName");
    }
    public void setProjectName(String item)
    {
        setString("projectName", item);
    }
    /**
     * Object:项目预算执行情况表单's 项目类型property 
     */
    public com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum getProjectType()
    {
        return com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum.getEnum(getString("projectType"));
    }
    public void setProjectType(com.kingdee.eas.custom.dataacquist.bill.app.ProjectTypeEnum item)
    {
		if (item != null) {
        setString("projectType", item.getValue());
		}
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("BC21DACB");
    }
}