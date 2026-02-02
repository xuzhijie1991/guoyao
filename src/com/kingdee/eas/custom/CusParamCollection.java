package com.kingdee.eas.custom;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CusParamCollection extends AbstractObjectCollection 
{
    public CusParamCollection()
    {
        super(CusParamInfo.class);
    }
    public boolean add(CusParamInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CusParamCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CusParamInfo item)
    {
        return removeObject(item);
    }
    public CusParamInfo get(int index)
    {
        return(CusParamInfo)getObject(index);
    }
    public CusParamInfo get(Object key)
    {
        return(CusParamInfo)getObject(key);
    }
    public void set(int index, CusParamInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CusParamInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CusParamInfo item)
    {
        return super.indexOf(item);
    }
}