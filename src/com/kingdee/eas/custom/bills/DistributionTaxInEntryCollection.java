package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DistributionTaxInEntryCollection extends AbstractObjectCollection 
{
    public DistributionTaxInEntryCollection()
    {
        super(DistributionTaxInEntryInfo.class);
    }
    public boolean add(DistributionTaxInEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DistributionTaxInEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DistributionTaxInEntryInfo item)
    {
        return removeObject(item);
    }
    public DistributionTaxInEntryInfo get(int index)
    {
        return(DistributionTaxInEntryInfo)getObject(index);
    }
    public DistributionTaxInEntryInfo get(Object key)
    {
        return(DistributionTaxInEntryInfo)getObject(key);
    }
    public void set(int index, DistributionTaxInEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DistributionTaxInEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DistributionTaxInEntryInfo item)
    {
        return super.indexOf(item);
    }
}