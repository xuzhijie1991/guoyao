package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ExpenseTypeAccountViewCollection extends AbstractObjectCollection 
{
    public ExpenseTypeAccountViewCollection()
    {
        super(ExpenseTypeAccountViewInfo.class);
    }
    public boolean add(ExpenseTypeAccountViewInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ExpenseTypeAccountViewCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ExpenseTypeAccountViewInfo item)
    {
        return removeObject(item);
    }
    public ExpenseTypeAccountViewInfo get(int index)
    {
        return(ExpenseTypeAccountViewInfo)getObject(index);
    }
    public ExpenseTypeAccountViewInfo get(Object key)
    {
        return(ExpenseTypeAccountViewInfo)getObject(key);
    }
    public void set(int index, ExpenseTypeAccountViewInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ExpenseTypeAccountViewInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ExpenseTypeAccountViewInfo item)
    {
        return super.indexOf(item);
    }
}