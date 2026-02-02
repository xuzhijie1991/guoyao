package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantBizTypeCollection extends AbstractObjectCollection 
{
    public TenantBizTypeCollection()
    {
        super(TenantBizTypeInfo.class);
    }
    public boolean add(TenantBizTypeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantBizTypeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantBizTypeInfo item)
    {
        return removeObject(item);
    }
    public TenantBizTypeInfo get(int index)
    {
        return(TenantBizTypeInfo)getObject(index);
    }
    public TenantBizTypeInfo get(Object key)
    {
        return(TenantBizTypeInfo)getObject(key);
    }
    public void set(int index, TenantBizTypeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantBizTypeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantBizTypeInfo item)
    {
        return super.indexOf(item);
    }
}