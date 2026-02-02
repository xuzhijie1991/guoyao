package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractCollection extends AbstractObjectCollection 
{
    public TenantContractCollection()
    {
        super(TenantContractInfo.class);
    }
    public boolean add(TenantContractInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractInfo item)
    {
        return removeObject(item);
    }
    public TenantContractInfo get(int index)
    {
        return(TenantContractInfo)getObject(index);
    }
    public TenantContractInfo get(Object key)
    {
        return(TenantContractInfo)getObject(key);
    }
    public void set(int index, TenantContractInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractInfo item)
    {
        return super.indexOf(item);
    }
}