package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentCAPEntryCollection extends AbstractObjectCollection 
{
    public PaymentCAPEntryCollection()
    {
        super(PaymentCAPEntryInfo.class);
    }
    public boolean add(PaymentCAPEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentCAPEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentCAPEntryInfo item)
    {
        return removeObject(item);
    }
    public PaymentCAPEntryInfo get(int index)
    {
        return(PaymentCAPEntryInfo)getObject(index);
    }
    public PaymentCAPEntryInfo get(Object key)
    {
        return(PaymentCAPEntryInfo)getObject(key);
    }
    public void set(int index, PaymentCAPEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentCAPEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentCAPEntryInfo item)
    {
        return super.indexOf(item);
    }
}