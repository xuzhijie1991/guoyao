package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerCashEntryCollection extends AbstractObjectCollection 
{
    public ContractsManagerCashEntryCollection()
    {
        super(ContractsManagerCashEntryInfo.class);
    }
    public boolean add(ContractsManagerCashEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerCashEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerCashEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerCashEntryInfo get(int index)
    {
        return(ContractsManagerCashEntryInfo)getObject(index);
    }
    public ContractsManagerCashEntryInfo get(Object key)
    {
        return(ContractsManagerCashEntryInfo)getObject(key);
    }
    public void set(int index, ContractsManagerCashEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerCashEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerCashEntryInfo item)
    {
        return super.indexOf(item);
    }
}