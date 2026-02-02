package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class VoucherTemplateEntryCollection extends AbstractObjectCollection 
{
    public VoucherTemplateEntryCollection()
    {
        super(VoucherTemplateEntryInfo.class);
    }
    public boolean add(VoucherTemplateEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(VoucherTemplateEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(VoucherTemplateEntryInfo item)
    {
        return removeObject(item);
    }
    public VoucherTemplateEntryInfo get(int index)
    {
        return(VoucherTemplateEntryInfo)getObject(index);
    }
    public VoucherTemplateEntryInfo get(Object key)
    {
        return(VoucherTemplateEntryInfo)getObject(key);
    }
    public void set(int index, VoucherTemplateEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(VoucherTemplateEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(VoucherTemplateEntryInfo item)
    {
        return super.indexOf(item);
    }
}