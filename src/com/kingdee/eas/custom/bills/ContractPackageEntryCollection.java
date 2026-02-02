package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractPackageEntryCollection extends AbstractObjectCollection 
{
    public ContractPackageEntryCollection()
    {
        super(ContractPackageEntryInfo.class);
    }
    public boolean add(ContractPackageEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractPackageEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractPackageEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractPackageEntryInfo get(int index)
    {
        return(ContractPackageEntryInfo)getObject(index);
    }
    public ContractPackageEntryInfo get(Object key)
    {
        return(ContractPackageEntryInfo)getObject(key);
    }
    public void set(int index, ContractPackageEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractPackageEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractPackageEntryInfo item)
    {
        return super.indexOf(item);
    }
}