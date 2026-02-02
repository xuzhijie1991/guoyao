package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractEntryCollection extends AbstractObjectCollection 
{
    public TenantContractEntryCollection()
    {
        super(TenantContractEntryInfo.class);
    }
    public boolean add(TenantContractEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractEntryInfo item)
    {
        return removeObject(item);
    }
    public TenantContractEntryInfo get(int index)
    {
        return(TenantContractEntryInfo)getObject(index);
    }
    public TenantContractEntryInfo get(Object key)
    {
        return(TenantContractEntryInfo)getObject(key);
    }
    public void set(int index, TenantContractEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractEntryInfo item)
    {
        return super.indexOf(item);
    }
}