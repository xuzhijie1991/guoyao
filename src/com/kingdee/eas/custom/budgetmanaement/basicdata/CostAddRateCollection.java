package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostAddRateCollection extends AbstractObjectCollection 
{
    public CostAddRateCollection()
    {
        super(CostAddRateInfo.class);
    }
    public boolean add(CostAddRateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostAddRateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostAddRateInfo item)
    {
        return removeObject(item);
    }
    public CostAddRateInfo get(int index)
    {
        return(CostAddRateInfo)getObject(index);
    }
    public CostAddRateInfo get(Object key)
    {
        return(CostAddRateInfo)getObject(key);
    }
    public void set(int index, CostAddRateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostAddRateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostAddRateInfo item)
    {
        return super.indexOf(item);
    }
}