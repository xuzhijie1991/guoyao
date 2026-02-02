package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AdjustInterestMatterFundEntryCollection extends AbstractObjectCollection 
{
    public AdjustInterestMatterFundEntryCollection()
    {
        super(AdjustInterestMatterFundEntryInfo.class);
    }
    public boolean add(AdjustInterestMatterFundEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AdjustInterestMatterFundEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AdjustInterestMatterFundEntryInfo item)
    {
        return removeObject(item);
    }
    public AdjustInterestMatterFundEntryInfo get(int index)
    {
        return(AdjustInterestMatterFundEntryInfo)getObject(index);
    }
    public AdjustInterestMatterFundEntryInfo get(Object key)
    {
        return(AdjustInterestMatterFundEntryInfo)getObject(key);
    }
    public void set(int index, AdjustInterestMatterFundEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AdjustInterestMatterFundEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AdjustInterestMatterFundEntryInfo item)
    {
        return super.indexOf(item);
    }
}