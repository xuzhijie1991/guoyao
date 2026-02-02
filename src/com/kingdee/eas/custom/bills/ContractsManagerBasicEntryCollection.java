package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerBasicEntryCollection extends AbstractObjectCollection 
{
    public ContractsManagerBasicEntryCollection()
    {
        super(ContractsManagerBasicEntryInfo.class);
    }
    public boolean add(ContractsManagerBasicEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerBasicEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerBasicEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerBasicEntryInfo get(int index)
    {
        return(ContractsManagerBasicEntryInfo)getObject(index);
    }
    public ContractsManagerBasicEntryInfo get(Object key)
    {
        return(ContractsManagerBasicEntryInfo)getObject(key);
    }
    public void set(int index, ContractsManagerBasicEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerBasicEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerBasicEntryInfo item)
    {
        return super.indexOf(item);
    }
}