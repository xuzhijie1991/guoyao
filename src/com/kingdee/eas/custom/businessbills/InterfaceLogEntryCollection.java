package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterfaceLogEntryCollection extends AbstractObjectCollection 
{
    public InterfaceLogEntryCollection()
    {
        super(InterfaceLogEntryInfo.class);
    }
    public boolean add(InterfaceLogEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterfaceLogEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterfaceLogEntryInfo item)
    {
        return removeObject(item);
    }
    public InterfaceLogEntryInfo get(int index)
    {
        return(InterfaceLogEntryInfo)getObject(index);
    }
    public InterfaceLogEntryInfo get(Object key)
    {
        return(InterfaceLogEntryInfo)getObject(key);
    }
    public void set(int index, InterfaceLogEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterfaceLogEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterfaceLogEntryInfo item)
    {
        return super.indexOf(item);
    }
}