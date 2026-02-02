package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostMapCollection extends AbstractObjectCollection 
{
    public CostMapCollection()
    {
        super(CostMapInfo.class);
    }
    public boolean add(CostMapInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostMapCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostMapInfo item)
    {
        return removeObject(item);
    }
    public CostMapInfo get(int index)
    {
        return(CostMapInfo)getObject(index);
    }
    public CostMapInfo get(Object key)
    {
        return(CostMapInfo)getObject(key);
    }
    public void set(int index, CostMapInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostMapInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostMapInfo item)
    {
        return super.indexOf(item);
    }
}