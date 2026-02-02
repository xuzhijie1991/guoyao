package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractPackageCollection extends AbstractObjectCollection 
{
    public ContractPackageCollection()
    {
        super(ContractPackageInfo.class);
    }
    public boolean add(ContractPackageInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractPackageCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractPackageInfo item)
    {
        return removeObject(item);
    }
    public ContractPackageInfo get(int index)
    {
        return(ContractPackageInfo)getObject(index);
    }
    public ContractPackageInfo get(Object key)
    {
        return(ContractPackageInfo)getObject(key);
    }
    public void set(int index, ContractPackageInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractPackageInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractPackageInfo item)
    {
        return super.indexOf(item);
    }
}