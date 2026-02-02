package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InvoiceMappingMoreInvoiceEntryCollection extends AbstractObjectCollection 
{
    public InvoiceMappingMoreInvoiceEntryCollection()
    {
        super(InvoiceMappingMoreInvoiceEntryInfo.class);
    }
    public boolean add(InvoiceMappingMoreInvoiceEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InvoiceMappingMoreInvoiceEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InvoiceMappingMoreInvoiceEntryInfo item)
    {
        return removeObject(item);
    }
    public InvoiceMappingMoreInvoiceEntryInfo get(int index)
    {
        return(InvoiceMappingMoreInvoiceEntryInfo)getObject(index);
    }
    public InvoiceMappingMoreInvoiceEntryInfo get(Object key)
    {
        return(InvoiceMappingMoreInvoiceEntryInfo)getObject(key);
    }
    public void set(int index, InvoiceMappingMoreInvoiceEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InvoiceMappingMoreInvoiceEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InvoiceMappingMoreInvoiceEntryInfo item)
    {
        return super.indexOf(item);
    }
}