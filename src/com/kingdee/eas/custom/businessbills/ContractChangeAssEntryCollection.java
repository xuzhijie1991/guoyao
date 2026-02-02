package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ContractChangeAssEntryCollection extends AbstractObjectCollection 
{
    public ContractChangeAssEntryCollection()
    {
        super(ContractChangeAssEntryInfo.class);
    }
    public boolean add(ContractChangeAssEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ContractChangeAssEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ContractChangeAssEntryInfo item)
    {
        return removeObject(item);
    }
    public ContractChangeAssEntryInfo get(int index)
    {
        return(ContractChangeAssEntryInfo)getObject(index);
    }
    public ContractChangeAssEntryInfo get(Object key)
    {
        return(ContractChangeAssEntryInfo)getObject(key);
    }
    public void set(int index, ContractChangeAssEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ContractChangeAssEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ContractChangeAssEntryInfo item)
    {
        return super.indexOf(item);
    }
}