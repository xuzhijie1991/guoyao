package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeLogCollection extends AbstractObjectCollection 
{
    public IncomeLogCollection()
    {
        super(IncomeLogInfo.class);
    }
    public boolean add(IncomeLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeLogInfo item)
    {
        return removeObject(item);
    }
    public IncomeLogInfo get(int index)
    {
        return(IncomeLogInfo)getObject(index);
    }
    public IncomeLogInfo get(Object key)
    {
        return(IncomeLogInfo)getObject(key);
    }
    public void set(int index, IncomeLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeLogInfo item)
    {
        return super.indexOf(item);
    }
}