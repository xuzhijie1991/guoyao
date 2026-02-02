package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractEleasingCodeBizPksInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractEleasingCodeBizPksInfo()
    {
        this("id");
    }
    protected AbstractEleasingCodeBizPksInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryCollection());
    }
    /**
     * Object: 交易码业务单据ID关联表 's 分录 property 
     */
    public com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.gl.cf.basedata.EleasingCodeBizPksEntryCollection)get("entrys");
    }
    /**
     * Object:交易码业务单据ID关联表's 是否生成凭证property 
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
     * Object:交易码业务单据ID关联表's 交易码property 
     */
    public String getEleasingCode()
    {
        return getString("eleasingCode");
    }
    public void setEleasingCode(String item)
    {
        setString("eleasingCode", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("E23563CA");
    }
}