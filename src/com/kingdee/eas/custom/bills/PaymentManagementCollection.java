package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PaymentManagementCollection extends AbstractObjectCollection 
{
    public PaymentManagementCollection()
    {
        super(PaymentManagementInfo.class);
    }
    public boolean add(PaymentManagementInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PaymentManagementCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PaymentManagementInfo item)
    {
        return removeObject(item);
    }
    public PaymentManagementInfo get(int index)
    {
        return(PaymentManagementInfo)getObject(index);
    }
    public PaymentManagementInfo get(Object key)
    {
        return(PaymentManagementInfo)getObject(key);
    }
    public void set(int index, PaymentManagementInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PaymentManagementInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PaymentManagementInfo item)
    {
        return super.indexOf(item);
    }
}