package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerOtherEntryCollection extends AbstractObjectCollection 
{
    public ContractsManagerOtherEntryCollection()
    {
        super(ContractsManagerOtherEntryInfo.class);
    }
    public boolean add(ContractsManagerOtherEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerOtherEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerOtherEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerOtherEntryInfo get(int index)
    {
        return(ContractsManagerOtherEntryInfo)getObject(index);
    }
    public ContractsManagerOtherEntryInfo get(Object key)
    {
        return(ContractsManagerOtherEntryInfo)getObject(key);
    }
    public void set(int index, ContractsManagerOtherEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerOtherEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerOtherEntryInfo item)
    {
        return super.indexOf(item);
    }
}