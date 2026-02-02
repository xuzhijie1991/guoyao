package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ConfirmIncomeEntryCollection extends AbstractObjectCollection 
{
    public ConfirmIncomeEntryCollection()
    {
        super(ConfirmIncomeEntryInfo.class);
    }
    public boolean add(ConfirmIncomeEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ConfirmIncomeEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ConfirmIncomeEntryInfo item)
    {
        return removeObject(item);
    }
    public ConfirmIncomeEntryInfo get(int index)
    {
        return(ConfirmIncomeEntryInfo)getObject(index);
    }
    public ConfirmIncomeEntryInfo get(Object key)
    {
        return(ConfirmIncomeEntryInfo)getObject(key);
    }
    public void set(int index, ConfirmIncomeEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ConfirmIncomeEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ConfirmIncomeEntryInfo item)
    {
        return super.indexOf(item);
    }
}