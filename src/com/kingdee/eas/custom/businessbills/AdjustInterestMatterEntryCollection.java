package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AdjustInterestMatterEntryCollection extends AbstractObjectCollection 
{
    public AdjustInterestMatterEntryCollection()
    {
        super(AdjustInterestMatterEntryInfo.class);
    }
    public boolean add(AdjustInterestMatterEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AdjustInterestMatterEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AdjustInterestMatterEntryInfo item)
    {
        return removeObject(item);
    }
    public AdjustInterestMatterEntryInfo get(int index)
    {
        return(AdjustInterestMatterEntryInfo)getObject(index);
    }
    public AdjustInterestMatterEntryInfo get(Object key)
    {
        return(AdjustInterestMatterEntryInfo)getObject(key);
    }
    public void set(int index, AdjustInterestMatterEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AdjustInterestMatterEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AdjustInterestMatterEntryInfo item)
    {
        return super.indexOf(item);
    }
}