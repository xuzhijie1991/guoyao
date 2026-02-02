package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenBizTypeCollection extends AbstractObjectCollection 
{
    public TenBizTypeCollection()
    {
        super(TenBizTypeInfo.class);
    }
    public boolean add(TenBizTypeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenBizTypeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenBizTypeInfo item)
    {
        return removeObject(item);
    }
    public TenBizTypeInfo get(int index)
    {
        return(TenBizTypeInfo)getObject(index);
    }
    public TenBizTypeInfo get(Object key)
    {
        return(TenBizTypeInfo)getObject(key);
    }
    public void set(int index, TenBizTypeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenBizTypeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenBizTypeInfo item)
    {
        return super.indexOf(item);
    }
}