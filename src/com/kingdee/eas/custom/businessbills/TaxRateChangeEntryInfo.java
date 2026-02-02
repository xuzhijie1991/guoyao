package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class TaxRateChangeEntryInfo extends AbstractTaxRateChangeEntryInfo implements Serializable 
{
    public TaxRateChangeEntryInfo()
    {
        super();
    }
    protected TaxRateChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
}