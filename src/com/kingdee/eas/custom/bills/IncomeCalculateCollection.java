package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeCalculateCollection extends AbstractObjectCollection 
{
    public IncomeCalculateCollection()
    {
        super(IncomeCalculateInfo.class);
    }
    public boolean add(IncomeCalculateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeCalculateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeCalculateInfo item)
    {
        return removeObject(item);
    }
    public IncomeCalculateInfo get(int index)
    {
        return(IncomeCalculateInfo)getObject(index);
    }
    public IncomeCalculateInfo get(Object key)
    {
        return(IncomeCalculateInfo)getObject(key);
    }
    public void set(int index, IncomeCalculateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeCalculateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeCalculateInfo item)
    {
        return super.indexOf(item);
    }
}