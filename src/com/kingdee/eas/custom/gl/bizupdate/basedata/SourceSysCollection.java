package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SourceSysCollection extends AbstractObjectCollection 
{
    public SourceSysCollection()
    {
        super(SourceSysInfo.class);
    }
    public boolean add(SourceSysInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SourceSysCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SourceSysInfo item)
    {
        return removeObject(item);
    }
    public SourceSysInfo get(int index)
    {
        return(SourceSysInfo)getObject(index);
    }
    public SourceSysInfo get(Object key)
    {
        return(SourceSysInfo)getObject(key);
    }
    public void set(int index, SourceSysInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SourceSysInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SourceSysInfo item)
    {
        return super.indexOf(item);
    }
}