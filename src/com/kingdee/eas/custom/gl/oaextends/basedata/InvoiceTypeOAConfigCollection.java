package com.kingdee.eas.custom.gl.oaextends.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InvoiceTypeOAConfigCollection extends AbstractObjectCollection 
{
    public InvoiceTypeOAConfigCollection()
    {
        super(InvoiceTypeOAConfigInfo.class);
    }
    public boolean add(InvoiceTypeOAConfigInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InvoiceTypeOAConfigCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InvoiceTypeOAConfigInfo item)
    {
        return removeObject(item);
    }
    public InvoiceTypeOAConfigInfo get(int index)
    {
        return(InvoiceTypeOAConfigInfo)getObject(index);
    }
    public InvoiceTypeOAConfigInfo get(Object key)
    {
        return(InvoiceTypeOAConfigInfo)getObject(key);
    }
    public void set(int index, InvoiceTypeOAConfigInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InvoiceTypeOAConfigInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InvoiceTypeOAConfigInfo item)
    {
        return super.indexOf(item);
    }
}