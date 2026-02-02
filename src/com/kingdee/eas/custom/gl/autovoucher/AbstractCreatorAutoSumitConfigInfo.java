package com.kingdee.eas.custom.gl.autovoucher;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractCreatorAutoSumitConfigInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractCreatorAutoSumitConfigInfo()
    {
        this("id");
    }
    protected AbstractCreatorAutoSumitConfigInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:凭证制单人配置's 是否生成凭证property 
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
     * Object: 凭证制单人配置 's 凭证制单人 property 
     */
    public com.kingdee.eas.base.permission.UserInfo getVoucherUser()
    {
        return (com.kingdee.eas.base.permission.UserInfo)get("voucherUser");
    }
    public void setVoucherUser(com.kingdee.eas.base.permission.UserInfo item)
    {
        put("voucherUser", item);
    }
    /**
     * Object:凭证制单人配置's 是否禁用property 
     */
    public boolean isDisable()
    {
        return getBoolean("disable");
    }
    public void setDisable(boolean item)
    {
        setBoolean("disable", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("B0BCFC8A");
    }
}