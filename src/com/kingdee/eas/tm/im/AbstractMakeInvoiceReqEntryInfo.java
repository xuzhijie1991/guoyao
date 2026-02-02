package com.kingdee.eas.tm.im;

import java.io.Serializable;
import com.kingdee.bos.dao.AbstractObjectValue;
import java.util.Locale;
import com.kingdee.util.TypeConversionUtils;
import com.kingdee.bos.util.BOSObjectType;


public class AbstractMakeInvoiceReqEntryInfo extends com.kingdee.eas.framework.BillEntryBaseInfo implements Serializable 
{
    public AbstractMakeInvoiceReqEntryInfo()
    {
        this("id");
    }
    protected AbstractMakeInvoiceReqEntryInfo(String pkField)
    {
        super(pkField);
    }
    /**
     * Object: 分录 's 单头 property 
     */
    public com.kingdee.eas.tm.im.MakeInvoiceReqInfo getParent()
    {
        return (com.kingdee.eas.tm.im.MakeInvoiceReqInfo)get("parent");
    }
    public void setParent(com.kingdee.eas.tm.im.MakeInvoiceReqInfo item)
    {
        put("parent", item);
    }
    /**
     * Object: 分录 's 物料 property 
     */
    public com.kingdee.eas.basedata.master.material.MaterialInfo getMaterial()
    {
        return (com.kingdee.eas.basedata.master.material.MaterialInfo)get("material");
    }
    public void setMaterial(com.kingdee.eas.basedata.master.material.MaterialInfo item)
    {
        put("material", item);
    }
    /**
     * Object:分录's 规格型号property 
     */
    public String getSpecs()
    {
        return getString("specs");
    }
    public void setSpecs(String item)
    {
        setString("specs", item);
    }
    /**
     * Object: 分录 's 开票计量单位 property 
     */
    public com.kingdee.eas.basedata.assistant.MeasureUnitInfo getUnit()
    {
        return (com.kingdee.eas.basedata.assistant.MeasureUnitInfo)get("unit");
    }
    public void setUnit(com.kingdee.eas.basedata.assistant.MeasureUnitInfo item)
    {
        put("unit", item);
    }
    /**
     * Object:分录's 开票数量property 
     */
    public java.math.BigDecimal getQty()
    {
        return getBigDecimal("qty");
    }
    public void setQty(java.math.BigDecimal item)
    {
        setBigDecimal("qty", item);
    }
    /**
     * Object: 分录 's 基本计量单位 property 
     */
    public com.kingdee.eas.basedata.assistant.MeasureUnitInfo getBaseUnit()
    {
        return (com.kingdee.eas.basedata.assistant.MeasureUnitInfo)get("baseUnit");
    }
    public void setBaseUnit(com.kingdee.eas.basedata.assistant.MeasureUnitInfo item)
    {
        put("baseUnit", item);
    }
    /**
     * Object:分录's 基本数量property 
     */
    public java.math.BigDecimal getBaseQty()
    {
        return getBigDecimal("baseQty");
    }
    public void setBaseQty(java.math.BigDecimal item)
    {
        setBigDecimal("baseQty", item);
    }
    /**
     * Object:分录's 含税单价property 
     */
    public java.math.BigDecimal getPrice()
    {
        return getBigDecimal("price");
    }
    public void setPrice(java.math.BigDecimal item)
    {
        setBigDecimal("price", item);
    }
    /**
     * Object:分录's 不含税单价property 
     */
    public java.math.BigDecimal getNoTaxPrice()
    {
        return getBigDecimal("noTaxPrice");
    }
    public void setNoTaxPrice(java.math.BigDecimal item)
    {
        setBigDecimal("noTaxPrice", item);
    }
    /**
     * Object:分录's 实际不含税单价property 
     */
    public java.math.BigDecimal getActualPrice()
    {
        return getBigDecimal("actualPrice");
    }
    public void setActualPrice(java.math.BigDecimal item)
    {
        setBigDecimal("actualPrice", item);
    }
    /**
     * Object:分录's 实际含税单价property 
     */
    public java.math.BigDecimal getActualTaxPrice()
    {
        return getBigDecimal("actualTaxPrice");
    }
    public void setActualTaxPrice(java.math.BigDecimal item)
    {
        setBigDecimal("actualTaxPrice", item);
    }
    /**
     * Object:分录's 税率property 
     */
    public java.math.BigDecimal getTaxRate()
    {
        return getBigDecimal("taxRate");
    }
    public void setTaxRate(java.math.BigDecimal item)
    {
        setBigDecimal("taxRate", item);
    }
    /**
     * Object:分录's 税额property 
     */
    public java.math.BigDecimal getTax()
    {
        return getBigDecimal("tax");
    }
    public void setTax(java.math.BigDecimal item)
    {
        setBigDecimal("tax", item);
    }
    /**
     * Object:分录's 税额本位币property 
     */
    public java.math.BigDecimal getTaxLocal()
    {
        return getBigDecimal("taxLocal");
    }
    public void setTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("taxLocal", item);
    }
    /**
     * Object:分录's 不含税金额property 
     */
    public java.math.BigDecimal getPriceExcludingTax()
    {
        return getBigDecimal("priceExcludingTax");
    }
    public void setPriceExcludingTax(java.math.BigDecimal item)
    {
        setBigDecimal("priceExcludingTax", item);
    }
    /**
     * Object:分录's 不含税金额本位币property 
     */
    public java.math.BigDecimal getPriceExcludingTaxLocal()
    {
        return getBigDecimal("priceExcludingTaxLocal");
    }
    public void setPriceExcludingTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("priceExcludingTaxLocal", item);
    }
    /**
     * Object:分录's 价税合计property 
     */
    public java.math.BigDecimal getPriceIncludingTax()
    {
        return getBigDecimal("priceIncludingTax");
    }
    public void setPriceIncludingTax(java.math.BigDecimal item)
    {
        setBigDecimal("priceIncludingTax", item);
    }
    /**
     * Object:分录's 价税合计本位币property 
     */
    public java.math.BigDecimal getPriceIncludingTaxLocal()
    {
        return getBigDecimal("priceIncludingTaxLocal");
    }
    public void setPriceIncludingTaxLocal(java.math.BigDecimal item)
    {
        setBigDecimal("priceIncludingTaxLocal", item);
    }
    /**
     * Object:分录's 折扣方式property 
     */
    public com.kingdee.eas.basedata.scm.common.DiscountModeEnum getDiscountType()
    {
        return com.kingdee.eas.basedata.scm.common.DiscountModeEnum.getEnum(getInt("discountType"));
    }
    public void setDiscountType(com.kingdee.eas.basedata.scm.common.DiscountModeEnum item)
    {
		if (item != null) {
        setInt("discountType", item.getValue());
		}
    }
    /**
     * Object:分录's 单位折扣(率)property 
     */
    public java.math.BigDecimal getDiscountRate()
    {
        return getBigDecimal("discountRate");
    }
    public void setDiscountRate(java.math.BigDecimal item)
    {
        setBigDecimal("discountRate", item);
    }
    /**
     * Object:分录's 折扣额property 
     */
    public java.math.BigDecimal getDiscountAmount()
    {
        return getBigDecimal("discountAmount");
    }
    public void setDiscountAmount(java.math.BigDecimal item)
    {
        setBigDecimal("discountAmount", item);
    }
    /**
     * Object:分录's 折扣额本位币property 
     */
    public java.math.BigDecimal getDiscountAmountLocal()
    {
        return getBigDecimal("discountAmountLocal");
    }
    public void setDiscountAmountLocal(java.math.BigDecimal item)
    {
        setBigDecimal("discountAmountLocal", item);
    }
    /**
     * Object:分录's 源单Idproperty 
     */
    public String getSourceBillId()
    {
        return getString("sourceBillId");
    }
    public void setSourceBillId(String item)
    {
        setString("sourceBillId", item);
    }
    /**
     * Object:分录's 源单据分录IDproperty 
     */
    public String getSourceBillEntryId()
    {
        return getString("sourceBillEntryId");
    }
    public void setSourceBillEntryId(String item)
    {
        setString("sourceBillEntryId", item);
    }
    /**
     * Object:分录's 核心单据类型property 
     */
    public String getCoreBillType()
    {
        return getString("coreBillType");
    }
    public void setCoreBillType(String item)
    {
        setString("coreBillType", item);
    }
    /**
     * Object:分录's 核心单据IDproperty 
     */
    public String getCoreBillId()
    {
        return getString("coreBillId");
    }
    public void setCoreBillId(String item)
    {
        setString("coreBillId", item);
    }
    /**
     * Object:分录's 核心单据分录IDproperty 
     */
    public String getCoreBillEntryId()
    {
        return getString("coreBillEntryId");
    }
    public void setCoreBillEntryId(String item)
    {
        setString("coreBillEntryId", item);
    }
    /**
     * Object:分录's 核心单据编号property 
     */
    public String getCoreBillNumber()
    {
        return getString("coreBillNumber");
    }
    public void setCoreBillNumber(String item)
    {
        setString("coreBillNumber", item);
    }
    /**
     * Object:分录's 核心单据行号property 
     */
    public int getCoreBillEntrySeq()
    {
        return getInt("coreBillEntrySeq");
    }
    public void setCoreBillEntrySeq(int item)
    {
        setInt("coreBillEntrySeq", item);
    }
    /**
     * Object:分录's 商品开票名称property 
     */
    public String getProductName()
    {
        return getString("productName");
    }
    public void setProductName(String item)
    {
        setString("productName", item);
    }
    /**
     * Object:分录's 开票单位property 
     */
    public String getUnitName()
    {
        return getString("unitName");
    }
    public void setUnitName(String item)
    {
        setString("unitName", item);
    }
    /**
     * Object:分录's 税收分类编码property 
     */
    public String getTaxClassificationCode()
    {
        return getString("taxClassificationCode");
    }
    public void setTaxClassificationCode(String item)
    {
        setString("taxClassificationCode", item);
    }
    /**
     * Object:分录's 备注property 
     */
    public String getRemark()
    {
        return getString("remark");
    }
    public void setRemark(String item)
    {
        setString("remark", item);
    }
    /**
     * Object:分录's 零数量property 
     */
    public boolean isIsQtyZero()
    {
        return getBoolean("isQtyZero");
    }
    public void setIsQtyZero(boolean item)
    {
        setBoolean("isQtyZero", item);
    }
    /**
     * Object:分录's 赠品property 
     */
    public boolean isIsPresent()
    {
        return getBoolean("isPresent");
    }
    public void setIsPresent(boolean item)
    {
        setBoolean("isPresent", item);
    }
    /**
     * Object: 分录 's 费用项目 property 
     */
    public com.kingdee.eas.basedata.scm.common.ExpenseItemInfo getExpenseItem()
    {
        return (com.kingdee.eas.basedata.scm.common.ExpenseItemInfo)get("expenseItem");
    }
    public void setExpenseItem(com.kingdee.eas.basedata.scm.common.ExpenseItemInfo item)
    {
        put("expenseItem", item);
    }
    public BOSObjectType getBOSType()
    {
        return new BOSObjectType("AC364F1D");
    }
}