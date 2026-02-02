package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class MoneyTypeCollection extends AbstractObjectCollection 
{
    public MoneyTypeCollection()
    {
        super(MoneyTypeInfo.class);
    }
    public boolean add(MoneyTypeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(MoneyTypeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(MoneyTypeInfo item)
    {
        return removeObject(item);
    }
    public MoneyTypeInfo get(int index)
    {
        return(MoneyTypeInfo)getObject(index);
    }
    public MoneyTypeInfo get(Object key)
    {
        return(MoneyTypeInfo)getObject(key);
    }
    public void set(int index, MoneyTypeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(MoneyTypeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(MoneyTypeInfo item)
    {
        return super.indexOf(item);
    }
}