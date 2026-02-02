package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ChangeManageAssEntryCollection extends AbstractObjectCollection 
{
    public ChangeManageAssEntryCollection()
    {
        super(ChangeManageAssEntryInfo.class);
    }
    public boolean add(ChangeManageAssEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ChangeManageAssEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ChangeManageAssEntryInfo item)
    {
        return removeObject(item);
    }
    public ChangeManageAssEntryInfo get(int index)
    {
        return(ChangeManageAssEntryInfo)getObject(index);
    }
    public ChangeManageAssEntryInfo get(Object key)
    {
        return(ChangeManageAssEntryInfo)getObject(key);
    }
    public void set(int index, ChangeManageAssEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ChangeManageAssEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ChangeManageAssEntryInfo item)
    {
        return super.indexOf(item);
    }
}