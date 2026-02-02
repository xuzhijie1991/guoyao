package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostAddTaxRateCollection extends AbstractObjectCollection 
{
    public CostAddTaxRateCollection()
    {
        super(CostAddTaxRateInfo.class);
    }
    public boolean add(CostAddTaxRateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostAddTaxRateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostAddTaxRateInfo item)
    {
        return removeObject(item);
    }
    public CostAddTaxRateInfo get(int index)
    {
        return(CostAddTaxRateInfo)getObject(index);
    }
    public CostAddTaxRateInfo get(Object key)
    {
        return(CostAddTaxRateInfo)getObject(key);
    }
    public void set(int index, CostAddTaxRateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostAddTaxRateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostAddTaxRateInfo item)
    {
        return super.indexOf(item);
    }
}