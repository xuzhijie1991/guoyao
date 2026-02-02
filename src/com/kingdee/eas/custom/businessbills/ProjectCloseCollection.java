package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ProjectCloseCollection extends AbstractObjectCollection 
{
    public ProjectCloseCollection()
    {
        super(ProjectCloseInfo.class);
    }
    public boolean add(ProjectCloseInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ProjectCloseCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ProjectCloseInfo item)
    {
        return removeObject(item);
    }
    public ProjectCloseInfo get(int index)
    {
        return(ProjectCloseInfo)getObject(index);
    }
    public ProjectCloseInfo get(Object key)
    {
        return(ProjectCloseInfo)getObject(key);
    }
    public void set(int index, ProjectCloseInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ProjectCloseInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ProjectCloseInfo item)
    {
        return super.indexOf(item);
    }
}