package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractOtherEntryCollection extends AbstractObjectCollection 
{
    public TenantContractOtherEntryCollection()
    {
        super(TenantContractOtherEntryInfo.class);
    }
    public boolean add(TenantContractOtherEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractOtherEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractOtherEntryInfo item)
    {
        return removeObject(item);
    }
    public TenantContractOtherEntryInfo get(int index)
    {
        return(TenantContractOtherEntryInfo)getObject(index);
    }
    public TenantContractOtherEntryInfo get(Object key)
    {
        return(TenantContractOtherEntryInfo)getObject(key);
    }
    public void set(int index, TenantContractOtherEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractOtherEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractOtherEntryInfo item)
    {
        return super.indexOf(item);
    }
}