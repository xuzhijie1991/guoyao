package com.kingdee.eas.custom.budgetmanaement.reportlog;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BudgetRunLogCollection extends AbstractObjectCollection 
{
    public BudgetRunLogCollection()
    {
        super(BudgetRunLogInfo.class);
    }
    public boolean add(BudgetRunLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BudgetRunLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BudgetRunLogInfo item)
    {
        return removeObject(item);
    }
    public BudgetRunLogInfo get(int index)
    {
        return(BudgetRunLogInfo)getObject(index);
    }
    public BudgetRunLogInfo get(Object key)
    {
        return(BudgetRunLogInfo)getObject(key);
    }
    public void set(int index, BudgetRunLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BudgetRunLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BudgetRunLogInfo item)
    {
        return super.indexOf(item);
    }
}