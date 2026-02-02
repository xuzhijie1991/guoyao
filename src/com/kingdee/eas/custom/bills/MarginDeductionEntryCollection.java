package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class MarginDeductionEntryCollection extends AbstractObjectCollection 
{
    public MarginDeductionEntryCollection()
    {
        super(MarginDeductionEntryInfo.class);
    }
    public boolean add(MarginDeductionEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(MarginDeductionEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(MarginDeductionEntryInfo item)
    {
        return removeObject(item);
    }
    public MarginDeductionEntryInfo get(int index)
    {
        return(MarginDeductionEntryInfo)getObject(index);
    }
    public MarginDeductionEntryInfo get(Object key)
    {
        return(MarginDeductionEntryInfo)getObject(key);
    }
    public void set(int index, MarginDeductionEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(MarginDeductionEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(MarginDeductionEntryInfo item)
    {
        return super.indexOf(item);
    }
}