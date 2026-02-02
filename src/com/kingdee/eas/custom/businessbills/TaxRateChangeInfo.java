package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class TaxRateChangeInfo extends AbstractTaxRateChangeInfo implements Serializable 
{
    public TaxRateChangeInfo()
    {
        super();
    }
    protected TaxRateChangeInfo(String pkField)
    {
        super(pkField);
    }
}