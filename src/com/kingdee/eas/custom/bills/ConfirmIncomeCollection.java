package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ConfirmIncomeCollection extends AbstractObjectCollection 
{
    public ConfirmIncomeCollection()
    {
        super(ConfirmIncomeInfo.class);
    }
    public boolean add(ConfirmIncomeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ConfirmIncomeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ConfirmIncomeInfo item)
    {
        return removeObject(item);
    }
    public ConfirmIncomeInfo get(int index)
    {
        return(ConfirmIncomeInfo)getObject(index);
    }
    public ConfirmIncomeInfo get(Object key)
    {
        return(ConfirmIncomeInfo)getObject(key);
    }
    public void set(int index, ConfirmIncomeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ConfirmIncomeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ConfirmIncomeInfo item)
    {
        return super.indexOf(item);
    }
}