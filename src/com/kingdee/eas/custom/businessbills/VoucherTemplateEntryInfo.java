package com.kingdee.eas.custom.businessbills;

import java.io.Serializable;

public class VoucherTemplateEntryInfo extends AbstractVoucherTemplateEntryInfo implements Serializable 
{
    public VoucherTemplateEntryInfo()
    {
        super();
    }
    protected VoucherTemplateEntryInfo(String pkField)
    {
        super(pkField);
    }
}