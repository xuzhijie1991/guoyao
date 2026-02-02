package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractCashEntryCollection extends AbstractObjectCollection 
{
    public TenantContractCashEntryCollection()
    {
        super(TenantContractCashEntryInfo.class);
    }
    public boolean add(TenantContractCashEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractCashEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractCashEntryInfo item)
    {
        return removeObject(item);
    }
    public TenantContractCashEntryInfo get(int index)
    {
        return(TenantContractCashEntryInfo)getObject(index);
    }
    public TenantContractCashEntryInfo get(Object key)
    {
        return(TenantContractCashEntryInfo)getObject(key);
    }
    public void set(int index, TenantContractCashEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractCashEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractCashEntryInfo item)
    {
        return super.indexOf(item);
    }
}