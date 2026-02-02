package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeCalculateEntryCollection extends AbstractObjectCollection 
{
    public IncomeCalculateEntryCollection()
    {
        super(IncomeCalculateEntryInfo.class);
    }
    public boolean add(IncomeCalculateEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeCalculateEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeCalculateEntryInfo item)
    {
        return removeObject(item);
    }
    public IncomeCalculateEntryInfo get(int index)
    {
        return(IncomeCalculateEntryInfo)getObject(index);
    }
    public IncomeCalculateEntryInfo get(Object key)
    {
        return(IncomeCalculateEntryInfo)getObject(key);
    }
    public void set(int index, IncomeCalculateEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeCalculateEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeCalculateEntryInfo item)
    {
        return super.indexOf(item);
    }
}