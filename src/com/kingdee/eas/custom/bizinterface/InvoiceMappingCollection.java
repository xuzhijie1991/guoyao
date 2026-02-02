package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InvoiceMappingCollection extends AbstractObjectCollection 
{
    public InvoiceMappingCollection()
    {
        super(InvoiceMappingInfo.class);
    }
    public boolean add(InvoiceMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InvoiceMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InvoiceMappingInfo item)
    {
        return removeObject(item);
    }
    public InvoiceMappingInfo get(int index)
    {
        return(InvoiceMappingInfo)getObject(index);
    }
    public InvoiceMappingInfo get(Object key)
    {
        return(InvoiceMappingInfo)getObject(key);
    }
    public void set(int index, InvoiceMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InvoiceMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InvoiceMappingInfo item)
    {
        return super.indexOf(item);
    }
}