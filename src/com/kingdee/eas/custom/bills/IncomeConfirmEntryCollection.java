package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeConfirmEntryCollection extends AbstractObjectCollection 
{
    public IncomeConfirmEntryCollection()
    {
        super(IncomeConfirmEntryInfo.class);
    }
    public boolean add(IncomeConfirmEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeConfirmEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeConfirmEntryInfo item)
    {
        return removeObject(item);
    }
    public IncomeConfirmEntryInfo get(int index)
    {
        return(IncomeConfirmEntryInfo)getObject(index);
    }
    public IncomeConfirmEntryInfo get(Object key)
    {
        return(IncomeConfirmEntryInfo)getObject(key);
    }
    public void set(int index, IncomeConfirmEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeConfirmEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeConfirmEntryInfo item)
    {
        return super.indexOf(item);
    }
}