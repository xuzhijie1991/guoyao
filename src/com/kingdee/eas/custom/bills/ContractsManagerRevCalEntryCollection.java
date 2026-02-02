package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerRevCalEntryCollection extends AbstractObjectCollection 
{
    public ContractsManagerRevCalEntryCollection()
    {
        super(ContractsManagerRevCalEntryInfo.class);
    }
    public boolean add(ContractsManagerRevCalEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerRevCalEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerRevCalEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerRevCalEntryInfo get(int index)
    {
        return(ContractsManagerRevCalEntryInfo)getObject(index);
    }
    public ContractsManagerRevCalEntryInfo get(Object key)
    {
        return(ContractsManagerRevCalEntryInfo)getObject(key);
    }
    public void set(int index, ContractsManagerRevCalEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerRevCalEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerRevCalEntryInfo item)
    {
        return super.indexOf(item);
    }
}