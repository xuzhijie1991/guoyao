package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeVerifyCollection extends AbstractObjectCollection 
{
    public IncomeVerifyCollection()
    {
        super(IncomeVerifyInfo.class);
    }
    public boolean add(IncomeVerifyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeVerifyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeVerifyInfo item)
    {
        return removeObject(item);
    }
    public IncomeVerifyInfo get(int index)
    {
        return(IncomeVerifyInfo)getObject(index);
    }
    public IncomeVerifyInfo get(Object key)
    {
        return(IncomeVerifyInfo)getObject(key);
    }
    public void set(int index, IncomeVerifyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeVerifyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeVerifyInfo item)
    {
        return super.indexOf(item);
    }
}