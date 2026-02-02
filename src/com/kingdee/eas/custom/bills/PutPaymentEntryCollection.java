package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PutPaymentEntryCollection extends AbstractObjectCollection 
{
    public PutPaymentEntryCollection()
    {
        super(PutPaymentEntryInfo.class);
    }
    public boolean add(PutPaymentEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PutPaymentEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PutPaymentEntryInfo item)
    {
        return removeObject(item);
    }
    public PutPaymentEntryInfo get(int index)
    {
        return(PutPaymentEntryInfo)getObject(index);
    }
    public PutPaymentEntryInfo get(Object key)
    {
        return(PutPaymentEntryInfo)getObject(key);
    }
    public void set(int index, PutPaymentEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PutPaymentEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PutPaymentEntryInfo item)
    {
        return super.indexOf(item);
    }
}