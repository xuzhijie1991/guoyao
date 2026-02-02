package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class VoucherTemplateCollection extends AbstractObjectCollection 
{
    public VoucherTemplateCollection()
    {
        super(VoucherTemplateInfo.class);
    }
    public boolean add(VoucherTemplateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(VoucherTemplateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(VoucherTemplateInfo item)
    {
        return removeObject(item);
    }
    public VoucherTemplateInfo get(int index)
    {
        return(VoucherTemplateInfo)getObject(index);
    }
    public VoucherTemplateInfo get(Object key)
    {
        return(VoucherTemplateInfo)getObject(key);
    }
    public void set(int index, VoucherTemplateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(VoucherTemplateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(VoucherTemplateInfo item)
    {
        return super.indexOf(item);
    }
}