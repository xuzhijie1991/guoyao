package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class VoucherTemplateInfo extends AbstractVoucherTemplateInfo implements Serializable 
{
    public VoucherTemplateInfo()
    {
        super();
    }
    protected VoucherTemplateInfo(String pkField)
    {
        super(pkField);
    }
}