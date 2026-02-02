package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ImplementationLPRCollection extends AbstractObjectCollection 
{
    public ImplementationLPRCollection()
    {
        super(ImplementationLPRInfo.class);
    }
    public boolean add(ImplementationLPRInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ImplementationLPRCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ImplementationLPRInfo item)
    {
        return removeObject(item);
    }
    public ImplementationLPRInfo get(int index)
    {
        return(ImplementationLPRInfo)getObject(index);
    }
    public ImplementationLPRInfo get(Object key)
    {
        return(ImplementationLPRInfo)getObject(key);
    }
    public void set(int index, ImplementationLPRInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ImplementationLPRInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ImplementationLPRInfo item)
    {
        return super.indexOf(item);
    }
}