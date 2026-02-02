package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SalesInvoiceBillEntryCollection extends AbstractObjectCollection 
{
    public SalesInvoiceBillEntryCollection()
    {
        super(SalesInvoiceBillEntryInfo.class);
    }
    public boolean add(SalesInvoiceBillEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SalesInvoiceBillEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SalesInvoiceBillEntryInfo item)
    {
        return removeObject(item);
    }
    public SalesInvoiceBillEntryInfo get(int index)
    {
        return(SalesInvoiceBillEntryInfo)getObject(index);
    }
    public SalesInvoiceBillEntryInfo get(Object key)
    {
        return(SalesInvoiceBillEntryInfo)getObject(key);
    }
    public void set(int index, SalesInvoiceBillEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SalesInvoiceBillEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SalesInvoiceBillEntryInfo item)
    {
        return super.indexOf(item);
    }
}