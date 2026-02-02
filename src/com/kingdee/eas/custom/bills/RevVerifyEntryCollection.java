package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RevVerifyEntryCollection extends AbstractObjectCollection 
{
    public RevVerifyEntryCollection()
    {
        super(RevVerifyEntryInfo.class);
    }
    public boolean add(RevVerifyEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RevVerifyEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RevVerifyEntryInfo item)
    {
        return removeObject(item);
    }
    public RevVerifyEntryInfo get(int index)
    {
        return(RevVerifyEntryInfo)getObject(index);
    }
    public RevVerifyEntryInfo get(Object key)
    {
        return(RevVerifyEntryInfo)getObject(key);
    }
    public void set(int index, RevVerifyEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RevVerifyEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RevVerifyEntryInfo item)
    {
        return super.indexOf(item);
    }
}