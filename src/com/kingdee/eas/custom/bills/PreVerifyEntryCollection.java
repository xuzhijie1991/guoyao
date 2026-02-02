package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PreVerifyEntryCollection extends AbstractObjectCollection 
{
    public PreVerifyEntryCollection()
    {
        super(PreVerifyEntryInfo.class);
    }
    public boolean add(PreVerifyEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PreVerifyEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PreVerifyEntryInfo item)
    {
        return removeObject(item);
    }
    public PreVerifyEntryInfo get(int index)
    {
        return(PreVerifyEntryInfo)getObject(index);
    }
    public PreVerifyEntryInfo get(Object key)
    {
        return(PreVerifyEntryInfo)getObject(key);
    }
    public void set(int index, PreVerifyEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PreVerifyEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PreVerifyEntryInfo item)
    {
        return super.indexOf(item);
    }
}