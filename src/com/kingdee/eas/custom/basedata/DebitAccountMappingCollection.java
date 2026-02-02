package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DebitAccountMappingCollection extends AbstractObjectCollection 
{
    public DebitAccountMappingCollection()
    {
        super(DebitAccountMappingInfo.class);
    }
    public boolean add(DebitAccountMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DebitAccountMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DebitAccountMappingInfo item)
    {
        return removeObject(item);
    }
    public DebitAccountMappingInfo get(int index)
    {
        return(DebitAccountMappingInfo)getObject(index);
    }
    public DebitAccountMappingInfo get(Object key)
    {
        return(DebitAccountMappingInfo)getObject(key);
    }
    public void set(int index, DebitAccountMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DebitAccountMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DebitAccountMappingInfo item)
    {
        return super.indexOf(item);
    }
}