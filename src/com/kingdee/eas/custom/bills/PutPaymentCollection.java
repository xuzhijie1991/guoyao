package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PutPaymentCollection extends AbstractObjectCollection 
{
    public PutPaymentCollection()
    {
        super(PutPaymentInfo.class);
    }
    public boolean add(PutPaymentInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PutPaymentCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PutPaymentInfo item)
    {
        return removeObject(item);
    }
    public PutPaymentInfo get(int index)
    {
        return(PutPaymentInfo)getObject(index);
    }
    public PutPaymentInfo get(Object key)
    {
        return(PutPaymentInfo)getObject(key);
    }
    public void set(int index, PutPaymentInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PutPaymentInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PutPaymentInfo item)
    {
        return super.indexOf(item);
    }
}