package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ChangeManageOtherEntryCollection extends AbstractObjectCollection 
{
    public ChangeManageOtherEntryCollection()
    {
        super(ChangeManageOtherEntryInfo.class);
    }
    public boolean add(ChangeManageOtherEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ChangeManageOtherEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ChangeManageOtherEntryInfo item)
    {
        return removeObject(item);
    }
    public ChangeManageOtherEntryInfo get(int index)
    {
        return(ChangeManageOtherEntryInfo)getObject(index);
    }
    public ChangeManageOtherEntryInfo get(Object key)
    {
        return(ChangeManageOtherEntryInfo)getObject(key);
    }
    public void set(int index, ChangeManageOtherEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ChangeManageOtherEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ChangeManageOtherEntryInfo item)
    {
        return super.indexOf(item);
    }
}