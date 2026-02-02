package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AdvanceManagementCollection extends AbstractObjectCollection 
{
    public AdvanceManagementCollection()
    {
        super(AdvanceManagementInfo.class);
    }
    public boolean add(AdvanceManagementInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AdvanceManagementCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AdvanceManagementInfo item)
    {
        return removeObject(item);
    }
    public AdvanceManagementInfo get(int index)
    {
        return(AdvanceManagementInfo)getObject(index);
    }
    public AdvanceManagementInfo get(Object key)
    {
        return(AdvanceManagementInfo)getObject(key);
    }
    public void set(int index, AdvanceManagementInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AdvanceManagementInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AdvanceManagementInfo item)
    {
        return super.indexOf(item);
    }
}