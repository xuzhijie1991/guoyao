package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractVoucherTemplateInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractVoucherTemplateInfo()
    {
        this("id");
    }
    protected AbstractVoucherTemplateInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.businessbills.VoucherTemplateEntryCollection());
    }
    /**
     * Object: 预制证模板 's 分录 property 
     */
    public com.kingdee.eas.custom.businessbills.VoucherTemplateEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.businessbills.VoucherTemplateEntryCollection)get("entrys");
    }
    /**
     * Object:预制证模板's 是否生成凭证property 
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
     * Object:预制证模板's 收款类型property 
     */
    public String getRevType()
    {
        return getString("revType");
    }
    public void setRevType(String item)
    {
        setString("revType", item);
    }
    /**
     * Object:预制证模板's 模板名称property 
     */
    public String getName()
    {
        return getString("name");
    }
    public void setName(String item)
    {
        setString("name", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2CE97301");
    }
}