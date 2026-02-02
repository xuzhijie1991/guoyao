package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostsTypeCollection extends AbstractObjectCollection 
{
    public CostsTypeCollection()
    {
        super(CostsTypeInfo.class);
    }
    public boolean add(CostsTypeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostsTypeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostsTypeInfo item)
    {
        return removeObject(item);
    }
    public CostsTypeInfo get(int index)
    {
        return(CostsTypeInfo)getObject(index);
    }
    public CostsTypeInfo get(Object key)
    {
        return(CostsTypeInfo)getObject(key);
    }
    public void set(int index, CostsTypeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostsTypeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostsTypeInfo item)
    {
        return super.indexOf(item);
    }
}