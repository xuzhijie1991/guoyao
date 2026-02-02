package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BudgetAndExecuteEntryCollection extends AbstractObjectCollection 
{
    public BudgetAndExecuteEntryCollection()
    {
        super(BudgetAndExecuteEntryInfo.class);
    }
    public boolean add(BudgetAndExecuteEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BudgetAndExecuteEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BudgetAndExecuteEntryInfo item)
    {
        return removeObject(item);
    }
    public BudgetAndExecuteEntryInfo get(int index)
    {
        return(BudgetAndExecuteEntryInfo)getObject(index);
    }
    public BudgetAndExecuteEntryInfo get(Object key)
    {
        return(BudgetAndExecuteEntryInfo)getObject(key);
    }
    public void set(int index, BudgetAndExecuteEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BudgetAndExecuteEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BudgetAndExecuteEntryInfo item)
    {
        return super.indexOf(item);
    }
}