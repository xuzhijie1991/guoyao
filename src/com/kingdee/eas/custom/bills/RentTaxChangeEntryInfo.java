package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class RentTaxChangeEntryInfo extends AbstractRentTaxChangeEntryInfo implements Serializable 
{
    public RentTaxChangeEntryInfo()
    {
        super();
    }
    protected RentTaxChangeEntryInfo(String pkField)
    {
        super(pkField);
    }
}