package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerEntryCollection extends AbstractObjectCollection 
{
    public ContractsManagerEntryCollection()
    {
        super(ContractsManagerEntryInfo.class);
    }
    public boolean add(ContractsManagerEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerEntryInfo get(int index)
    {
        return(ContractsManagerEntryInfo)getObject(index);
    }
    public ContractsManagerEntryInfo get(Object key)
    {
        return(ContractsManagerEntryInfo)getObject(key);
    }
    public void set(int index, ContractsManagerEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerEntryInfo item)
    {
        return super.indexOf(item);
    }
}