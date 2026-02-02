package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class RentManageInfo extends AbstractRentManageInfo implements Serializable 
{
    public RentManageInfo()
    {
        super();
    }
    protected RentManageInfo(String pkField)
    {
        super(pkField);
    }
}