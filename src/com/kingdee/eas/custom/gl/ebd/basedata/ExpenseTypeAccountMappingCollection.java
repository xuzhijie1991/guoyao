package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ExpenseTypeAccountMappingCollection extends AbstractObjectCollection 
{
    public ExpenseTypeAccountMappingCollection()
    {
        super(ExpenseTypeAccountMappingInfo.class);
    }
    public boolean add(ExpenseTypeAccountMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ExpenseTypeAccountMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ExpenseTypeAccountMappingInfo item)
    {
        return removeObject(item);
    }
    public ExpenseTypeAccountMappingInfo get(int index)
    {
        return(ExpenseTypeAccountMappingInfo)getObject(index);
    }
    public ExpenseTypeAccountMappingInfo get(Object key)
    {
        return(ExpenseTypeAccountMappingInfo)getObject(key);
    }
    public void set(int index, ExpenseTypeAccountMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ExpenseTypeAccountMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ExpenseTypeAccountMappingInfo item)
    {
        return super.indexOf(item);
    }
}