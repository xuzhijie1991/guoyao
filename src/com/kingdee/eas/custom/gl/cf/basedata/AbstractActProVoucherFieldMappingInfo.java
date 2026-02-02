package com.kingdee.eas.custom.gl.cf.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractActProVoucherFieldMappingInfo extends com.kingdee.eas.framework.DataBaseInfo implements Serializable 
{
    public AbstractActProVoucherFieldMappingInfo()
    {
        this("id");
    }
    protected AbstractActProVoucherFieldMappingInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object:Ô¤ÖÆÖ¤¸¨ÖúÕÊ×Ö¶ÎÓ³Éä's ×Ö¶Îproperty 
     */
    public String getField()
    {
        return getString("field");
    }
    public void setField(String item)
    {
        setString("field", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("6A4C1B41");
    }
}