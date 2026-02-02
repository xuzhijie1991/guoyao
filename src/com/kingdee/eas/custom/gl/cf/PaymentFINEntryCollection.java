package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentFINEntryCollection extends AbstractObjectCollection 
{
    public PaymentFINEntryCollection()
    {
        super(PaymentFINEntryInfo.class);
    }
    public boolean add(PaymentFINEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentFINEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentFINEntryInfo item)
    {
        return removeObject(item);
    }
    public PaymentFINEntryInfo get(int index)
    {
        return(PaymentFINEntryInfo)getObject(index);
    }
    public PaymentFINEntryInfo get(Object key)
    {
        return(PaymentFINEntryInfo)getObject(key);
    }
    public void set(int index, PaymentFINEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentFINEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentFINEntryInfo item)
    {
        return super.indexOf(item);
    }
}