package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class MarginDeductionCollection extends AbstractObjectCollection 
{
    public MarginDeductionCollection()
    {
        super(MarginDeductionInfo.class);
    }
    public boolean add(MarginDeductionInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(MarginDeductionCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(MarginDeductionInfo item)
    {
        return removeObject(item);
    }
    public MarginDeductionInfo get(int index)
    {
        return(MarginDeductionInfo)getObject(index);
    }
    public MarginDeductionInfo get(Object key)
    {
        return(MarginDeductionInfo)getObject(key);
    }
    public void set(int index, MarginDeductionInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(MarginDeductionInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(MarginDeductionInfo item)
    {
        return super.indexOf(item);
    }
}