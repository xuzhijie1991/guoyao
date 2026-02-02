package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReceptManageCollection extends AbstractObjectCollection 
{
    public ReceptManageCollection()
    {
        super(ReceptManageInfo.class);
    }
    public boolean add(ReceptManageInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReceptManageCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReceptManageInfo item)
    {
        return removeObject(item);
    }
    public ReceptManageInfo get(int index)
    {
        return(ReceptManageInfo)getObject(index);
    }
    public ReceptManageInfo get(Object key)
    {
        return(ReceptManageInfo)getObject(key);
    }
    public void set(int index, ReceptManageInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReceptManageInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReceptManageInfo item)
    {
        return super.indexOf(item);
    }
}