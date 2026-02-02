package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReceptInvoiceCancelCollection extends AbstractObjectCollection 
{
    public ReceptInvoiceCancelCollection()
    {
        super(ReceptInvoiceCancelInfo.class);
    }
    public boolean add(ReceptInvoiceCancelInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReceptInvoiceCancelCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReceptInvoiceCancelInfo item)
    {
        return removeObject(item);
    }
    public ReceptInvoiceCancelInfo get(int index)
    {
        return(ReceptInvoiceCancelInfo)getObject(index);
    }
    public ReceptInvoiceCancelInfo get(Object key)
    {
        return(ReceptInvoiceCancelInfo)getObject(key);
    }
    public void set(int index, ReceptInvoiceCancelInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReceptInvoiceCancelInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReceptInvoiceCancelInfo item)
    {
        return super.indexOf(item);
    }
}