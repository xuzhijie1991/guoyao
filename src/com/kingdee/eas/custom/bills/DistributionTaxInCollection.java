package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DistributionTaxInCollection extends AbstractObjectCollection 
{
    public DistributionTaxInCollection()
    {
        super(DistributionTaxInInfo.class);
    }
    public boolean add(DistributionTaxInInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DistributionTaxInCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DistributionTaxInInfo item)
    {
        return removeObject(item);
    }
    public DistributionTaxInInfo get(int index)
    {
        return(DistributionTaxInInfo)getObject(index);
    }
    public DistributionTaxInInfo get(Object key)
    {
        return(DistributionTaxInInfo)getObject(key);
    }
    public void set(int index, DistributionTaxInInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DistributionTaxInInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DistributionTaxInInfo item)
    {
        return super.indexOf(item);
    }
}