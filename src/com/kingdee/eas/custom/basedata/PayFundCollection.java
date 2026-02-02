package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PayFundCollection extends AbstractObjectCollection 
{
    public PayFundCollection()
    {
        super(PayFundInfo.class);
    }
    public boolean add(PayFundInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PayFundCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PayFundInfo item)
    {
        return removeObject(item);
    }
    public PayFundInfo get(int index)
    {
        return(PayFundInfo)getObject(index);
    }
    public PayFundInfo get(Object key)
    {
        return(PayFundInfo)getObject(key);
    }
    public void set(int index, PayFundInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PayFundInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PayFundInfo item)
    {
        return super.indexOf(item);
    }
}