package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractPackageRentCountCollection extends AbstractObjectCollection 
{
    public ContractPackageRentCountCollection()
    {
        super(ContractPackageRentCountInfo.class);
    }
    public boolean add(ContractPackageRentCountInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractPackageRentCountCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractPackageRentCountInfo item)
    {
        return removeObject(item);
    }
    public ContractPackageRentCountInfo get(int index)
    {
        return(ContractPackageRentCountInfo)getObject(index);
    }
    public ContractPackageRentCountInfo get(Object key)
    {
        return(ContractPackageRentCountInfo)getObject(key);
    }
    public void set(int index, ContractPackageRentCountInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractPackageRentCountInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractPackageRentCountInfo item)
    {
        return super.indexOf(item);
    }
}