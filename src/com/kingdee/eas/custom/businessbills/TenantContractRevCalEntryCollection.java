package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TenantContractRevCalEntryCollection extends AbstractObjectCollection 
{
    public TenantContractRevCalEntryCollection()
    {
        super(TenantContractRevCalEntryInfo.class);
    }
    public boolean add(TenantContractRevCalEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TenantContractRevCalEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TenantContractRevCalEntryInfo item)
    {
        return removeObject(item);
    }
    public TenantContractRevCalEntryInfo get(int index)
    {
        return(TenantContractRevCalEntryInfo)getObject(index);
    }
    public TenantContractRevCalEntryInfo get(Object key)
    {
        return(TenantContractRevCalEntryInfo)getObject(key);
    }
    public void set(int index, TenantContractRevCalEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TenantContractRevCalEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TenantContractRevCalEntryInfo item)
    {
        return super.indexOf(item);
    }
}