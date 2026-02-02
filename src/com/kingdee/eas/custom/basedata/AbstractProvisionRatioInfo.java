package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractProvisionRatioInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractProvisionRatioInfo()
    {
        this("id");
    }
    protected AbstractProvisionRatioInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:计提比例's 计提比例property 
     */
    public java.math.BigDecimal getProRatio()
    {
        return getBigDecimal("proRatio");
    }
    public void setProRatio(java.math.BigDecimal item)
    {
        setBigDecimal("proRatio", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("9065FF9E");
    }
}