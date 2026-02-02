package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractBasAssChangeTaxInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractBasAssChangeTaxInfo()
    {
        this("id");
    }
    protected AbstractBasAssChangeTaxInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.BasAssChangeTaxEntryCollection());
    }
    /**
     * Object: 基础资产税率变更 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.BasAssChangeTaxEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.BasAssChangeTaxEntryCollection)get("entrys");
    }
    /**
     * Object:基础资产税率变更's 是否生成凭证property 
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
     * Object:基础资产税率变更's 修改个数property 
     */
    public int getChangeCount()
    {
        return getInt("changeCount");
    }
    public void setChangeCount(int item)
    {
        setInt("changeCount", item);
    }
    /**
     * Object:基础资产税率变更's 修改日期property 
     */
    public java.util.Date getUpdateDate()
    {
        return getDate("updateDate");
    }
    public void setUpdateDate(java.util.Date item)
    {
        setDate("updateDate", item);
    }
    /**
     * Object:基础资产税率变更's 凭证信息property 
     */
    public String getErrorMsg4Voucher()
    {
        return getString("errorMsg4Voucher");
    }
    public void setErrorMsg4Voucher(String item)
    {
        setString("errorMsg4Voucher", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2F4BE007");
    }
}