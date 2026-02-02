package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ChangeManageEntryCollection extends AbstractObjectCollection 
{
    public ChangeManageEntryCollection()
    {
        super(ChangeManageEntryInfo.class);
    }
    public boolean add(ChangeManageEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ChangeManageEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ChangeManageEntryInfo item)
    {
        return removeObject(item);
    }
    public ChangeManageEntryInfo get(int index)
    {
        return(ChangeManageEntryInfo)getObject(index);
    }
    public ChangeManageEntryInfo get(Object key)
    {
        return(ChangeManageEntryInfo)getObject(key);
    }
    public void set(int index, ChangeManageEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ChangeManageEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ChangeManageEntryInfo item)
    {
        return super.indexOf(item);
    }
}