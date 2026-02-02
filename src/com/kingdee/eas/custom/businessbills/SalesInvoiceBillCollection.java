package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SalesInvoiceBillCollection extends AbstractObjectCollection 
{
    public SalesInvoiceBillCollection()
    {
        super(SalesInvoiceBillInfo.class);
    }
    public boolean add(SalesInvoiceBillInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SalesInvoiceBillCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SalesInvoiceBillInfo item)
    {
        return removeObject(item);
    }
    public SalesInvoiceBillInfo get(int index)
    {
        return(SalesInvoiceBillInfo)getObject(index);
    }
    public SalesInvoiceBillInfo get(Object key)
    {
        return(SalesInvoiceBillInfo)getObject(key);
    }
    public void set(int index, SalesInvoiceBillInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SalesInvoiceBillInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SalesInvoiceBillInfo item)
    {
        return super.indexOf(item);
    }
}