package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeDistributionCollection extends AbstractObjectCollection 
{
    public IncomeDistributionCollection()
    {
        super(IncomeDistributionInfo.class);
    }
    public boolean add(IncomeDistributionInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeDistributionCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeDistributionInfo item)
    {
        return removeObject(item);
    }
    public IncomeDistributionInfo get(int index)
    {
        return(IncomeDistributionInfo)getObject(index);
    }
    public IncomeDistributionInfo get(Object key)
    {
        return(IncomeDistributionInfo)getObject(key);
    }
    public void set(int index, IncomeDistributionInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeDistributionInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeDistributionInfo item)
    {
        return super.indexOf(item);
    }
}