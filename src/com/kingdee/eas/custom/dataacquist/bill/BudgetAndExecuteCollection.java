package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BudgetAndExecuteCollection extends AbstractObjectCollection 
{
    public BudgetAndExecuteCollection()
    {
        super(BudgetAndExecuteInfo.class);
    }
    public boolean add(BudgetAndExecuteInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BudgetAndExecuteCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BudgetAndExecuteInfo item)
    {
        return removeObject(item);
    }
    public BudgetAndExecuteInfo get(int index)
    {
        return(BudgetAndExecuteInfo)getObject(index);
    }
    public BudgetAndExecuteInfo get(Object key)
    {
        return(BudgetAndExecuteInfo)getObject(key);
    }
    public void set(int index, BudgetAndExecuteInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BudgetAndExecuteInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BudgetAndExecuteInfo item)
    {
        return super.indexOf(item);
    }
}