package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DepartmentCollection extends AbstractObjectCollection 
{
    public DepartmentCollection()
    {
        super(DepartmentInfo.class);
    }
    public boolean add(DepartmentInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DepartmentCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DepartmentInfo item)
    {
        return removeObject(item);
    }
    public DepartmentInfo get(int index)
    {
        return(DepartmentInfo)getObject(index);
    }
    public DepartmentInfo get(Object key)
    {
        return(DepartmentInfo)getObject(key);
    }
    public void set(int index, DepartmentInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DepartmentInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DepartmentInfo item)
    {
        return super.indexOf(item);
    }
}