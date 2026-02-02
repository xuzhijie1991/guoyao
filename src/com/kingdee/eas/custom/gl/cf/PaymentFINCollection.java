package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentFINCollection extends AbstractObjectCollection 
{
    public PaymentFINCollection()
    {
        super(PaymentFINInfo.class);
    }
    public boolean add(PaymentFINInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentFINCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentFINInfo item)
    {
        return removeObject(item);
    }
    public PaymentFINInfo get(int index)
    {
        return(PaymentFINInfo)getObject(index);
    }
    public PaymentFINInfo get(Object key)
    {
        return(PaymentFINInfo)getObject(key);
    }
    public void set(int index, PaymentFINInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentFINInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentFINInfo item)
    {
        return super.indexOf(item);
    }
}