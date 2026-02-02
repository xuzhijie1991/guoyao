package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SummaryLPRCollection extends AbstractObjectCollection 
{
    public SummaryLPRCollection()
    {
        super(SummaryLPRInfo.class);
    }
    public boolean add(SummaryLPRInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SummaryLPRCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SummaryLPRInfo item)
    {
        return removeObject(item);
    }
    public SummaryLPRInfo get(int index)
    {
        return(SummaryLPRInfo)getObject(index);
    }
    public SummaryLPRInfo get(Object key)
    {
        return(SummaryLPRInfo)getObject(key);
    }
    public void set(int index, SummaryLPRInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SummaryLPRInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SummaryLPRInfo item)
    {
        return super.indexOf(item);
    }
}