package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractDebitAccountMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractDebitAccountMappingInfo()
    {
        this("id");
    }
    protected AbstractDebitAccountMappingInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:借方科目映射表's 是否出表property 
     */
    public String getIsOutTable()
    {
        return getString("isOutTable");
    }
    public void setIsOutTable(String item)
    {
        setString("isOutTable", item);
    }
    /**
     * Object:借方科目映射表's 款项类型property 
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
     * Object:借方科目映射表's 业务类型property 
     */
    public String getBizType()
    {
        return getString("bizType");
    }
    public void setBizType(String item)
    {
        setString("bizType", item);
    }
    /**
     * Object:借方科目映射表's 会计科目编码property 
     */
    public String getAccountNum()
    {
        return getString("accountNum");
    }
    public void setAccountNum(String item)
    {
        setString("accountNum", item);
    }
    /**
     * Object:借方科目映射表's 核算项目property 
     */
    public String getAssistantProject()
    {
        return getString("assistantProject");
    }
    public void setAssistantProject(String item)
    {
        setString("assistantProject", item);
    }
    /**
     * Object:借方科目映射表's 是否包含保理委贷property 
     */
    public boolean isIsContainFactor()
    {
        return getBoolean("isContainFactor");
    }
    public void setIsContainFactor(boolean item)
    {
        setBoolean("isContainFactor", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5F1D0385");
    }
}