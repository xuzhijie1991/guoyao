package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractAssEntryCollection extends AbstractObjectCollection 
{
    public TenantContractAssEntryCollection()
    {
        super(TenantContractAssEntryInfo.class);
    }
    public boolean add(TenantContractAssEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractAssEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractAssEntryInfo item)
    {
        return removeObject(item);
    }
    public TenantContractAssEntryInfo get(int index)
    {
        return(TenantContractAssEntryInfo)getObject(index);
    }
    public TenantContractAssEntryInfo get(Object key)
    {
        return(TenantContractAssEntryInfo)getObject(key);
    }
    public void set(int index, TenantContractAssEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractAssEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractAssEntryInfo item)
    {
        return super.indexOf(item);
    }
}