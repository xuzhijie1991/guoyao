package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class TaxRateInfo extends AbstractTaxRateInfo implements Serializable 
{
    public TaxRateInfo()
    {
        super();
    }
    protected TaxRateInfo(String pkField)
    {
        super(pkField);
    }
}