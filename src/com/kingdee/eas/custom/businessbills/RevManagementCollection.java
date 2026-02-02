package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RevManagementCollection extends AbstractObjectCollection 
{
    public RevManagementCollection()
    {
        super(RevManagementInfo.class);
    }
    public boolean add(RevManagementInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RevManagementCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RevManagementInfo item)
    {
        return removeObject(item);
    }
    public RevManagementInfo get(int index)
    {
        return(RevManagementInfo)getObject(index);
    }
    public RevManagementInfo get(Object key)
    {
        return(RevManagementInfo)getObject(key);
    }
    public void set(int index, RevManagementInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RevManagementInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RevManagementInfo item)
    {
        return super.indexOf(item);
    }
}