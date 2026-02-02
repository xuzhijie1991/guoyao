package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentRFEntryCollection extends AbstractObjectCollection 
{
    public PaymentRFEntryCollection()
    {
        super(PaymentRFEntryInfo.class);
    }
    public boolean add(PaymentRFEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentRFEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentRFEntryInfo item)
    {
        return removeObject(item);
    }
    public PaymentRFEntryInfo get(int index)
    {
        return(PaymentRFEntryInfo)getObject(index);
    }
    public PaymentRFEntryInfo get(Object key)
    {
        return(PaymentRFEntryInfo)getObject(key);
    }
    public void set(int index, PaymentRFEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentRFEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentRFEntryInfo item)
    {
        return super.indexOf(item);
    }
}