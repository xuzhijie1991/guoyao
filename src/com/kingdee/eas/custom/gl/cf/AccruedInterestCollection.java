package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AccruedInterestCollection extends AbstractObjectCollection 
{
    public AccruedInterestCollection()
    {
        super(AccruedInterestInfo.class);
    }
    public boolean add(AccruedInterestInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AccruedInterestCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AccruedInterestInfo item)
    {
        return removeObject(item);
    }
    public AccruedInterestInfo get(int index)
    {
        return(AccruedInterestInfo)getObject(index);
    }
    public AccruedInterestInfo get(Object key)
    {
        return(AccruedInterestInfo)getObject(key);
    }
    public void set(int index, AccruedInterestInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AccruedInterestInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AccruedInterestInfo item)
    {
        return super.indexOf(item);
    }
}