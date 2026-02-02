package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AdvanceManagementEntryCollection extends AbstractObjectCollection 
{
    public AdvanceManagementEntryCollection()
    {
        super(AdvanceManagementEntryInfo.class);
    }
    public boolean add(AdvanceManagementEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AdvanceManagementEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AdvanceManagementEntryInfo item)
    {
        return removeObject(item);
    }
    public AdvanceManagementEntryInfo get(int index)
    {
        return(AdvanceManagementEntryInfo)getObject(index);
    }
    public AdvanceManagementEntryInfo get(Object key)
    {
        return(AdvanceManagementEntryInfo)getObject(key);
    }
    public void set(int index, AdvanceManagementEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AdvanceManagementEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AdvanceManagementEntryInfo item)
    {
        return super.indexOf(item);
    }
}