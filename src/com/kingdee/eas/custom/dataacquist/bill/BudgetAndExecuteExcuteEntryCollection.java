package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BudgetAndExecuteExcuteEntryCollection extends AbstractObjectCollection 
{
    public BudgetAndExecuteExcuteEntryCollection()
    {
        super(BudgetAndExecuteExcuteEntryInfo.class);
    }
    public boolean add(BudgetAndExecuteExcuteEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BudgetAndExecuteExcuteEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BudgetAndExecuteExcuteEntryInfo item)
    {
        return removeObject(item);
    }
    public BudgetAndExecuteExcuteEntryInfo get(int index)
    {
        return(BudgetAndExecuteExcuteEntryInfo)getObject(index);
    }
    public BudgetAndExecuteExcuteEntryInfo get(Object key)
    {
        return(BudgetAndExecuteExcuteEntryInfo)getObject(key);
    }
    public void set(int index, BudgetAndExecuteExcuteEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BudgetAndExecuteExcuteEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BudgetAndExecuteExcuteEntryInfo item)
    {
        return super.indexOf(item);
    }
}