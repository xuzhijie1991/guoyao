package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentCAPCollection extends AbstractObjectCollection 
{
    public PaymentCAPCollection()
    {
        super(PaymentCAPInfo.class);
    }
    public boolean add(PaymentCAPInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentCAPCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentCAPInfo item)
    {
        return removeObject(item);
    }
    public PaymentCAPInfo get(int index)
    {
        return(PaymentCAPInfo)getObject(index);
    }
    public PaymentCAPInfo get(Object key)
    {
        return(PaymentCAPInfo)getObject(key);
    }
    public void set(int index, PaymentCAPInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentCAPInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentCAPInfo item)
    {
        return super.indexOf(item);
    }
}