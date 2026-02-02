package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeConfirmCollection extends AbstractObjectCollection 
{
    public IncomeConfirmCollection()
    {
        super(IncomeConfirmInfo.class);
    }
    public boolean add(IncomeConfirmInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeConfirmCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeConfirmInfo item)
    {
        return removeObject(item);
    }
    public IncomeConfirmInfo get(int index)
    {
        return(IncomeConfirmInfo)getObject(index);
    }
    public IncomeConfirmInfo get(Object key)
    {
        return(IncomeConfirmInfo)getObject(key);
    }
    public void set(int index, IncomeConfirmInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeConfirmInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeConfirmInfo item)
    {
        return super.indexOf(item);
    }
}