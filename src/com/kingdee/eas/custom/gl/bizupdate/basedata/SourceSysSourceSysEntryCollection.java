package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SourceSysSourceSysEntryCollection extends AbstractObjectCollection 
{
    public SourceSysSourceSysEntryCollection()
    {
        super(SourceSysSourceSysEntryInfo.class);
    }
    public boolean add(SourceSysSourceSysEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SourceSysSourceSysEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SourceSysSourceSysEntryInfo item)
    {
        return removeObject(item);
    }
    public SourceSysSourceSysEntryInfo get(int index)
    {
        return(SourceSysSourceSysEntryInfo)getObject(index);
    }
    public SourceSysSourceSysEntryInfo get(Object key)
    {
        return(SourceSysSourceSysEntryInfo)getObject(key);
    }
    public void set(int index, SourceSysSourceSysEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SourceSysSourceSysEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SourceSysSourceSysEntryInfo item)
    {
        return super.indexOf(item);
    }
}