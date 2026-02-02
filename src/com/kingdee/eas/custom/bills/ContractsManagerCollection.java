package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractsManagerCollection extends AbstractObjectCollection 
{
    public ContractsManagerCollection()
    {
        super(ContractsManagerInfo.class);
    }
    public boolean add(ContractsManagerInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractsManagerCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractsManagerInfo item)
    {
        return removeObject(item);
    }
    public ContractsManagerInfo get(int index)
    {
        return(ContractsManagerInfo)getObject(index);
    }
    public ContractsManagerInfo get(Object key)
    {
        return(ContractsManagerInfo)getObject(key);
    }
    public void set(int index, ContractsManagerInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractsManagerInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractsManagerInfo item)
    {
        return super.indexOf(item);
    }
}