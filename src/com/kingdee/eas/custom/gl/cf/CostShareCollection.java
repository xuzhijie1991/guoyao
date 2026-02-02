package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostShareCollection extends AbstractObjectCollection 
{
    public CostShareCollection()
    {
        super(CostShareInfo.class);
    }
    public boolean add(CostShareInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostShareCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostShareInfo item)
    {
        return removeObject(item);
    }
    public CostShareInfo get(int index)
    {
        return(CostShareInfo)getObject(index);
    }
    public CostShareInfo get(Object key)
    {
        return(CostShareInfo)getObject(key);
    }
    public void set(int index, CostShareInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostShareInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostShareInfo item)
    {
        return super.indexOf(item);
    }
}