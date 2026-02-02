package com.kingdee.eas.custom.bills;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractReceiptManagementInfo extends com.kingdee.eas.framework.CoreBillBaseInfo implements Serializable 
{
    public AbstractReceiptManagementInfo()
    {
        this("id");
    }
    protected AbstractReceiptManagementInfo(String pkField)
    {
        super(pkField);
        put("entrys", new com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection());
    }
    /**
     * Object: 收款管理 's 分录 property 
     */
    public com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection getEntrys()
    {
        return (com.kingdee.eas.custom.bills.ReceiptManagementEntryCollection)get("entrys");
    }
    /**
     * Object:收款管理's 是否生成凭证property 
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
     * Object:收款管理's 网银编码(已弃用)property 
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
     * Object:收款管理's 业务场景property 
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
     * Object:收款管理's 是否生成预制证property 
     */
    public boolean isIsActPro()
    {
        return getBoolean("IsActPro");
    }
    public void setIsActPro(boolean item)
    {
        setBoolean("IsActPro", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("5D0037D4");
    }
}