package com.kingdee.eas.custom.basedata;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractPrefabricatedCertMappingRoleDetialInfo extends com.kingdee.eas.framework.CoreBillEntryBaseInfo implements Serializable 
{
    public AbstractPrefabricatedCertMappingRoleDetialInfo()
    {
        this("id");
    }
    protected AbstractPrefabricatedCertMappingRoleDetialInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 映射明细 's null property 
     */
    public com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo getParent()
    {
        return (com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.custom.basedata.PrefabricatedCertMappingInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 映射明细 's 借方科目 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getDebitEntry()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("debitEntry");
    }
    public void setDebitEntry(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("debitEntry", item);
    }
    /**
     * Object: 映射明细 's 贷方科目 property 
     */
    public com.kingdee.eas.basedata.master.account.AccountViewInfo getLendingEntry()
    {
        return (com.kingdee.eas.basedata.master.account.AccountViewInfo)get("lendingEntry");
    }
    public void setLendingEntry(com.kingdee.eas.basedata.master.account.AccountViewInfo item)
    {
        put("lendingEntry", item);
    }
    /**
     * Object:映射明细's 借方辅助核算项1取数Sqlproperty 
     */
    public String getDebitPro1GetDataSql()
    {
        return getString("debitPro1GetDataSql");
    }
    public void setDebitPro1GetDataSql(String item)
    {
        setString("debitPro1GetDataSql", item);
    }
    /**
     * Object:映射明细's 借方辅助核算项2取数Sqlproperty 
     */
    public String getDebitPro2GetDataSql()
    {
        return getString("debitPro2GetDataSql");
    }
    public void setDebitPro2GetDataSql(String item)
    {
        setString("debitPro2GetDataSql", item);
    }
    /**
     * Object:映射明细's 贷方辅助核算项1取数Sqlproperty 
     */
    public String getLendingPro1GetDataSql()
    {
        return getString("lendingPro1GetDataSql");
    }
    public void setLendingPro1GetDataSql(String item)
    {
        setString("lendingPro1GetDataSql", item);
    }
    /**
     * Object:映射明细's 贷方辅助核算项2取数Sqlproperty 
     */
    public String getLendingPro2GetDataSql()
    {
        return getString("lendingPro2GetDataSql");
    }
    public void setLendingPro2GetDataSql(String item)
    {
        setString("lendingPro2GetDataSql", item);
    }
    /**
     * Object:映射明细's 状态property 
     */
    public com.kingdee.eas.custom.businessbills.tenantStatus getBillStatus()
    {
        return com.kingdee.eas.custom.businessbills.tenantStatus.getEnum(getString("billStatus"));
    }
    public void setBillStatus(com.kingdee.eas.custom.businessbills.tenantStatus item)
    {
		if (item != null) {
        setString("billStatus", item.getValue());
		}
    }
    /**
     * Object:映射明细's 预留字段1property 
     */
    public String getReserved1()
    {
        return getString("reserved1");
    }
    public void setReserved1(String item)
    {
        setString("reserved1", item);
    }
    /**
     * Object:映射明细's 预留字段property 
     */
    public String getReserved2()
    {
        return getString("reserved2");
    }
    public void setReserved2(String item)
    {
        setString("reserved2", item);
    }
    /**
     * Object:映射明细's 字段名称property 
     */
    public String getFiledName()
    {
        return getString("filedName");
    }
    public void setFiledName(String item)
    {
        setString("filedName", item);
    }
    /**
     * Object:映射明细's 字段编码property 
     */
    public String getFiledNumber()
    {
        return getString("filedNumber");
    }
    public void setFiledNumber(String item)
    {
        setString("filedNumber", item);
    }
    /**
     * Object:映射明细's 是否表头property 
     */
    public boolean isIsHeader()
    {
        return getBoolean("isHeader");
    }
    public void setIsHeader(boolean item)
    {
        setBoolean("isHeader", item);
    }
    /**
     * Object: 映射明细 's 其他判断条件 property 
     */
    public com.kingdee.eas.custom.basedata.VoucherTempConditionInfo getConditions()
    {
        return (com.kingdee.eas.custom.basedata.VoucherTempConditionInfo)get("conditions");
    }
    public void setConditions(com.kingdee.eas.custom.basedata.VoucherTempConditionInfo item)
    {
        put("conditions", item);
    }
    /**
     * Object:映射明细's 收付对象（是否默认供应商）property 
     */
    public boolean isIsDefaultSupplier()
    {
        return getBoolean("isDefaultSupplier");
    }
    public void setIsDefaultSupplier(boolean item)
    {
        setBoolean("isDefaultSupplier", item);
    }
    /**
     * Object:映射明细's 是否起租property 
     */
    public boolean isIsRentend()
    {
        return getBoolean("isRentend");
    }
    public void setIsRentend(boolean item)
    {
        setBoolean("isRentend", item);
    }
    /**
     * Object:映射明细's 是否出表property 
     */
    public boolean isIsOutTable()
    {
        return getBoolean("isOutTable");
    }
    public void setIsOutTable(boolean item)
    {
        setBoolean("isOutTable", item);
    }
    /**
     * Object:映射明细's 是否预收property 
     */
    public boolean isIsReady()
    {
        return getBoolean("isReady");
    }
    public void setIsReady(boolean item)
    {
        setBoolean("isReady", item);
    }
    /**
     * Object: 映射明细 's 业务类型 property 
     */
    public com.kingdee.eas.custom.basedata.TenBizTypeInfo getTenBizType()
    {
        return (com.kingdee.eas.custom.basedata.TenBizTypeInfo)get("tenBizType");
    }
    public void setTenBizType(com.kingdee.eas.custom.basedata.TenBizTypeInfo item)
    {
        put("tenBizType", item);
    }
    /**
     * Object: 映射明细 's 费用类型 property 
     */
    public com.kingdee.eas.custom.basedata.CostTypeInfo getChargeType()
    {
        return (com.kingdee.eas.custom.basedata.CostTypeInfo)get("chargeType");
    }
    public void setChargeType(com.kingdee.eas.custom.basedata.CostTypeInfo item)
    {
        put("chargeType", item);
    }
    /**
     * Object: 映射明细 's 付款方式 property 
     */
    public com.kingdee.eas.custom.basedata.PayFundInfo getPayWay()
    {
        return (com.kingdee.eas.custom.basedata.PayFundInfo)get("payWay");
    }
    public void setPayWay(com.kingdee.eas.custom.basedata.PayFundInfo item)
    {
        put("payWay", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("2B189D8F");
    }
}