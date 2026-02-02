package com.kingdee.eas.custom.demo;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterfaceDetailsCollection extends AbstractObjectCollection 
{
    public InterfaceDetailsCollection()
    {
        super(InterfaceDetailsInfo.class);
    }
    public boolean add(InterfaceDetailsInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterfaceDetailsCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterfaceDetailsInfo item)
    {
        return removeObject(item);
    }
    public InterfaceDetailsInfo get(int index)
    {
        return(InterfaceDetailsInfo)getObject(index);
    }
    public InterfaceDetailsInfo get(Object key)
    {
        return(InterfaceDetailsInfo)getObject(key);
    }
    public void set(int index, InterfaceDetailsInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterfaceDetailsInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterfaceDetailsInfo item)
    {
        return super.indexOf(item);
    }
}