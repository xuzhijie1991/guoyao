package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeSummaryEntryCollection extends AbstractObjectCollection 
{
    public IncomeSummaryEntryCollection()
    {
        super(IncomeSummaryEntryInfo.class);
    }
    public boolean add(IncomeSummaryEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeSummaryEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeSummaryEntryInfo item)
    {
        return removeObject(item);
    }
    public IncomeSummaryEntryInfo get(int index)
    {
        return(IncomeSummaryEntryInfo)getObject(index);
    }
    public IncomeSummaryEntryInfo get(Object key)
    {
        return(IncomeSummaryEntryInfo)getObject(key);
    }
    public void set(int index, IncomeSummaryEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeSummaryEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeSummaryEntryInfo item)
    {
        return super.indexOf(item);
    }
}