package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ExpenseTypeAccountMappingEntryCollection extends AbstractObjectCollection 
{
    public ExpenseTypeAccountMappingEntryCollection()
    {
        super(ExpenseTypeAccountMappingEntryInfo.class);
    }
    public boolean add(ExpenseTypeAccountMappingEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ExpenseTypeAccountMappingEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ExpenseTypeAccountMappingEntryInfo item)
    {
        return removeObject(item);
    }
    public ExpenseTypeAccountMappingEntryInfo get(int index)
    {
        return(ExpenseTypeAccountMappingEntryInfo)getObject(index);
    }
    public ExpenseTypeAccountMappingEntryInfo get(Object key)
    {
        return(ExpenseTypeAccountMappingEntryInfo)getObject(key);
    }
    public void set(int index, ExpenseTypeAccountMappingEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ExpenseTypeAccountMappingEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ExpenseTypeAccountMappingEntryInfo item)
    {
        return super.indexOf(item);
    }
}