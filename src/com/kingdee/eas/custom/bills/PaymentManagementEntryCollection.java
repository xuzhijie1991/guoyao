package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentManagementEntryCollection extends AbstractObjectCollection 
{
    public PaymentManagementEntryCollection()
    {
        super(PaymentManagementEntryInfo.class);
    }
    public boolean add(PaymentManagementEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentManagementEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentManagementEntryInfo item)
    {
        return removeObject(item);
    }
    public PaymentManagementEntryInfo get(int index)
    {
        return(PaymentManagementEntryInfo)getObject(index);
    }
    public PaymentManagementEntryInfo get(Object key)
    {
        return(PaymentManagementEntryInfo)getObject(key);
    }
    public void set(int index, PaymentManagementEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentManagementEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentManagementEntryInfo item)
    {
        return super.indexOf(item);
    }
}