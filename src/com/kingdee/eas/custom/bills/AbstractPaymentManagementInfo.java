package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPaymentManagementInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractPaymentManagementInfo()
    {
        this("id");
    }
    protected AbstractPaymentManagementInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.PaymentManagementEntryCollection());
    }
    /**
     * Object: 付款管理 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.PaymentManagementEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.PaymentManagementEntryCollection)get("entrys");
    }
    /**
     * Object:付款管理's 是否生成凭证property 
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
     * Object:付款管理's 网银编码(已弃用)property 
     */
    public String getInterNumber()
    {
        return getString("InterNumber");
    }
    public void setInterNumber(String item)
    {
        setString("InterNumber", item);
    }
    /**
     * Object:付款管理's 业务场景property 
     */
    public com.kingdee.eas.custom.businessbills.BusinessScenariosEnum getBusinessScenarios()
    {
        return com.kingdee.eas.custom.businessbills.BusinessScenariosEnum.getEnum(getString("businessScenarios"));
    }
    public void setBusinessScenarios(com.kingdee.eas.custom.businessbills.BusinessScenariosEnum item)
    {
		if (item != null) {
        setString("businessScenarios", item.getValue());
		}
    }
    /**
     * Object:付款管理's 是否生成预制证property 
     */
    public boolean isCFIsActPro()
    {
        return getBoolean("CFIsActPro");
    }
    public void setCFIsActPro(boolean item)
    {
        setBoolean("CFIsActPro", item);
    }
    /**
     * Object:付款管理's 日志IDproperty 
     */
    public String getLogId()
    {
        return getString("logId");
    }
    public void setLogId(String item)
    {
        setString("logId", item);
    }
    /**
     * Object:付款管理's 凭证信息property 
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
        return new BOSObjectType("33BF0E22");
    }
}