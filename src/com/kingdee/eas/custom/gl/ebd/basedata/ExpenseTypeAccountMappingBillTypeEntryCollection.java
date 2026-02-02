package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ExpenseTypeAccountMappingBillTypeEntryCollection extends AbstractObjectCollection 
{
    public ExpenseTypeAccountMappingBillTypeEntryCollection()
    {
        super(ExpenseTypeAccountMappingBillTypeEntryInfo.class);
    }
    public boolean add(ExpenseTypeAccountMappingBillTypeEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ExpenseTypeAccountMappingBillTypeEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ExpenseTypeAccountMappingBillTypeEntryInfo item)
    {
        return removeObject(item);
    }
    public ExpenseTypeAccountMappingBillTypeEntryInfo get(int index)
    {
        return(ExpenseTypeAccountMappingBillTypeEntryInfo)getObject(index);
    }
    public ExpenseTypeAccountMappingBillTypeEntryInfo get(Object key)
    {
        return(ExpenseTypeAccountMappingBillTypeEntryInfo)getObject(key);
    }
    public void set(int index, ExpenseTypeAccountMappingBillTypeEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ExpenseTypeAccountMappingBillTypeEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ExpenseTypeAccountMappingBillTypeEntryInfo item)
    {
        return super.indexOf(item);
    }
}