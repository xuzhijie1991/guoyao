package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CustomerNameChangeCollection extends AbstractObjectCollection 
{
    public CustomerNameChangeCollection()
    {
        super(CustomerNameChangeInfo.class);
    }
    public boolean add(CustomerNameChangeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CustomerNameChangeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CustomerNameChangeInfo item)
    {
        return removeObject(item);
    }
    public CustomerNameChangeInfo get(int index)
    {
        return(CustomerNameChangeInfo)getObject(index);
    }
    public CustomerNameChangeInfo get(Object key)
    {
        return(CustomerNameChangeInfo)getObject(key);
    }
    public void set(int index, CustomerNameChangeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CustomerNameChangeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CustomerNameChangeInfo item)
    {
        return super.indexOf(item);
    }
}