package com.kingdee.eas.custom.gl.customer;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CustomerNameChangeEntryCollection extends AbstractObjectCollection 
{
    public CustomerNameChangeEntryCollection()
    {
        super(CustomerNameChangeEntryInfo.class);
    }
    public boolean add(CustomerNameChangeEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CustomerNameChangeEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CustomerNameChangeEntryInfo item)
    {
        return removeObject(item);
    }
    public CustomerNameChangeEntryInfo get(int index)
    {
        return(CustomerNameChangeEntryInfo)getObject(index);
    }
    public CustomerNameChangeEntryInfo get(Object key)
    {
        return(CustomerNameChangeEntryInfo)getObject(key);
    }
    public void set(int index, CustomerNameChangeEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CustomerNameChangeEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CustomerNameChangeEntryInfo item)
    {
        return super.indexOf(item);
    }
}