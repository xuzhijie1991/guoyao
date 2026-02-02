package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BasAssChangeTaxEntryCollection extends AbstractObjectCollection 
{
    public BasAssChangeTaxEntryCollection()
    {
        super(BasAssChangeTaxEntryInfo.class);
    }
    public boolean add(BasAssChangeTaxEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BasAssChangeTaxEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BasAssChangeTaxEntryInfo item)
    {
        return removeObject(item);
    }
    public BasAssChangeTaxEntryInfo get(int index)
    {
        return(BasAssChangeTaxEntryInfo)getObject(index);
    }
    public BasAssChangeTaxEntryInfo get(Object key)
    {
        return(BasAssChangeTaxEntryInfo)getObject(key);
    }
    public void set(int index, BasAssChangeTaxEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BasAssChangeTaxEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BasAssChangeTaxEntryInfo item)
    {
        return super.indexOf(item);
    }
}