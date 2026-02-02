package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReverseAndMergePeriodCollection extends AbstractObjectCollection 
{
    public ReverseAndMergePeriodCollection()
    {
        super(ReverseAndMergePeriodInfo.class);
    }
    public boolean add(ReverseAndMergePeriodInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReverseAndMergePeriodCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReverseAndMergePeriodInfo item)
    {
        return removeObject(item);
    }
    public ReverseAndMergePeriodInfo get(int index)
    {
        return(ReverseAndMergePeriodInfo)getObject(index);
    }
    public ReverseAndMergePeriodInfo get(Object key)
    {
        return(ReverseAndMergePeriodInfo)getObject(key);
    }
    public void set(int index, ReverseAndMergePeriodInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReverseAndMergePeriodInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReverseAndMergePeriodInfo item)
    {
        return super.indexOf(item);
    }
}