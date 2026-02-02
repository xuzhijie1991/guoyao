package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AdjustInterestMatterCollection extends AbstractObjectCollection 
{
    public AdjustInterestMatterCollection()
    {
        super(AdjustInterestMatterInfo.class);
    }
    public boolean add(AdjustInterestMatterInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AdjustInterestMatterCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AdjustInterestMatterInfo item)
    {
        return removeObject(item);
    }
    public AdjustInterestMatterInfo get(int index)
    {
        return(AdjustInterestMatterInfo)getObject(index);
    }
    public AdjustInterestMatterInfo get(Object key)
    {
        return(AdjustInterestMatterInfo)getObject(key);
    }
    public void set(int index, AdjustInterestMatterInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AdjustInterestMatterInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AdjustInterestMatterInfo item)
    {
        return super.indexOf(item);
    }
}