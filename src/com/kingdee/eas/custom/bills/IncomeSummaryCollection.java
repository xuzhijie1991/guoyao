package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeSummaryCollection extends AbstractObjectCollection 
{
    public IncomeSummaryCollection()
    {
        super(IncomeSummaryInfo.class);
    }
    public boolean add(IncomeSummaryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeSummaryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeSummaryInfo item)
    {
        return removeObject(item);
    }
    public IncomeSummaryInfo get(int index)
    {
        return(IncomeSummaryInfo)getObject(index);
    }
    public IncomeSummaryInfo get(Object key)
    {
        return(IncomeSummaryInfo)getObject(key);
    }
    public void set(int index, IncomeSummaryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeSummaryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeSummaryInfo item)
    {
        return super.indexOf(item);
    }
}