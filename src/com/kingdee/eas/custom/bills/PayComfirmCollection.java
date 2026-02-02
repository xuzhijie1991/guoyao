package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PayComfirmCollection extends AbstractObjectCollection 
{
    public PayComfirmCollection()
    {
        super(PayComfirmInfo.class);
    }
    public boolean add(PayComfirmInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PayComfirmCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PayComfirmInfo item)
    {
        return removeObject(item);
    }
    public PayComfirmInfo get(int index)
    {
        return(PayComfirmInfo)getObject(index);
    }
    public PayComfirmInfo get(Object key)
    {
        return(PayComfirmInfo)getObject(key);
    }
    public void set(int index, PayComfirmInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PayComfirmInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PayComfirmInfo item)
    {
        return super.indexOf(item);
    }
}