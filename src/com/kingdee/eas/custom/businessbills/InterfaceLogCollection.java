package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterfaceLogCollection extends AbstractObjectCollection 
{
    public InterfaceLogCollection()
    {
        super(InterfaceLogInfo.class);
    }
    public boolean add(InterfaceLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterfaceLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterfaceLogInfo item)
    {
        return removeObject(item);
    }
    public InterfaceLogInfo get(int index)
    {
        return(InterfaceLogInfo)getObject(index);
    }
    public InterfaceLogInfo get(Object key)
    {
        return(InterfaceLogInfo)getObject(key);
    }
    public void set(int index, InterfaceLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterfaceLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterfaceLogInfo item)
    {
        return super.indexOf(item);
    }
}