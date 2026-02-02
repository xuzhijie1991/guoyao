package com.kingdee.eas.custom.bills;

import java.io.Serializable;

public class RentTaxChangeInfo extends AbstractRentTaxChangeInfo implements Serializable 
{
    public RentTaxChangeInfo()
    {
        super();
    }
    protected RentTaxChangeInfo(String pkField)
    {
        super(pkField);
    }
}