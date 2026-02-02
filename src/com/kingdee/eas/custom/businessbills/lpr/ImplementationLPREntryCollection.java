package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ImplementationLPREntryCollection extends AbstractObjectCollection 
{
    public ImplementationLPREntryCollection()
    {
        super(ImplementationLPREntryInfo.class);
    }
    public boolean add(ImplementationLPREntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ImplementationLPREntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ImplementationLPREntryInfo item)
    {
        return removeObject(item);
    }
    public ImplementationLPREntryInfo get(int index)
    {
        return(ImplementationLPREntryInfo)getObject(index);
    }
    public ImplementationLPREntryInfo get(Object key)
    {
        return(ImplementationLPREntryInfo)getObject(key);
    }
    public void set(int index, ImplementationLPREntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ImplementationLPREntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ImplementationLPREntryInfo item)
    {
        return super.indexOf(item);
    }
}