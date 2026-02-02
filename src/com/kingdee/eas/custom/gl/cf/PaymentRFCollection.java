package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentRFCollection extends AbstractObjectCollection 
{
    public PaymentRFCollection()
    {
        super(PaymentRFInfo.class);
    }
    public boolean add(PaymentRFInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentRFCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentRFInfo item)
    {
        return removeObject(item);
    }
    public PaymentRFInfo get(int index)
    {
        return(PaymentRFInfo)getObject(index);
    }
    public PaymentRFInfo get(Object key)
    {
        return(PaymentRFInfo)getObject(key);
    }
    public void set(int index, PaymentRFInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentRFInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentRFInfo item)
    {
        return super.indexOf(item);
    }
}