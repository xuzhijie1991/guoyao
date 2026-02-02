package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RentManageCollection extends AbstractObjectCollection 
{
    public RentManageCollection()
    {
        super(RentManageInfo.class);
    }
    public boolean add(RentManageInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RentManageCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RentManageInfo item)
    {
        return removeObject(item);
    }
    public RentManageInfo get(int index)
    {
        return(RentManageInfo)getObject(index);
    }
    public RentManageInfo get(Object key)
    {
        return(RentManageInfo)getObject(key);
    }
    public void set(int index, RentManageInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RentManageInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RentManageInfo item)
    {
        return super.indexOf(item);
    }
}