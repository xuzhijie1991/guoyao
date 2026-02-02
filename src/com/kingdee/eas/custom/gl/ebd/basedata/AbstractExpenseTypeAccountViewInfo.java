package com.kingdee.eas.custom.gl.ebd.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractExpenseTypeAccountViewInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractExpenseTypeAccountViewInfo()
    {
        this("id");
    }
    protected AbstractExpenseTypeAccountViewInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 费用预算系统所需科目维护 's 会计科目 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getAccountView()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("accountView");
    }
    public void setAccountView(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("accountView", item);
    }
    /**
     * Object:费用预算系统所需科目维护's 是否包含下级property 
     */
    public boolean isIsContainDown()
    {
        return getBoolean("isContainDown");
    }
    public void setIsContainDown(boolean item)
    {
        setBoolean("isContainDown", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("02DE3CA8");
    }
}