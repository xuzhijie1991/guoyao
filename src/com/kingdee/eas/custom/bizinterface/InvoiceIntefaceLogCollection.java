package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InvoiceIntefaceLogCollection extends AbstractObjectCollection 
{
    public InvoiceIntefaceLogCollection()
    {
        super(InvoiceIntefaceLogInfo.class);
    }
    public boolean add(InvoiceIntefaceLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InvoiceIntefaceLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InvoiceIntefaceLogInfo item)
    {
        return removeObject(item);
    }
    public InvoiceIntefaceLogInfo get(int index)
    {
        return(InvoiceIntefaceLogInfo)getObject(index);
    }
    public InvoiceIntefaceLogInfo get(Object key)
    {
        return(InvoiceIntefaceLogInfo)getObject(key);
    }
    public void set(int index, InvoiceIntefaceLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InvoiceIntefaceLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InvoiceIntefaceLogInfo item)
    {
        return super.indexOf(item);
    }
}