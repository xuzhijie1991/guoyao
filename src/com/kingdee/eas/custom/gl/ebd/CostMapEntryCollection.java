package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostMapEntryCollection extends AbstractObjectCollection 
{
    public CostMapEntryCollection()
    {
        super(CostMapEntryInfo.class);
    }
    public boolean add(CostMapEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostMapEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostMapEntryInfo item)
    {
        return removeObject(item);
    }
    public CostMapEntryInfo get(int index)
    {
        return(CostMapEntryInfo)getObject(index);
    }
    public CostMapEntryInfo get(Object key)
    {
        return(CostMapEntryInfo)getObject(key);
    }
    public void set(int index, CostMapEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostMapEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostMapEntryInfo item)
    {
        return super.indexOf(item);
    }
}