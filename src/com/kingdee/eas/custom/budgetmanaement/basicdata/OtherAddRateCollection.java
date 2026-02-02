package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class OtherAddRateCollection extends AbstractObjectCollection 
{
    public OtherAddRateCollection()
    {
        super(OtherAddRateInfo.class);
    }
    public boolean add(OtherAddRateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(OtherAddRateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(OtherAddRateInfo item)
    {
        return removeObject(item);
    }
    public OtherAddRateInfo get(int index)
    {
        return(OtherAddRateInfo)getObject(index);
    }
    public OtherAddRateInfo get(Object key)
    {
        return(OtherAddRateInfo)getObject(key);
    }
    public void set(int index, OtherAddRateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(OtherAddRateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(OtherAddRateInfo item)
    {
        return super.indexOf(item);
    }
}