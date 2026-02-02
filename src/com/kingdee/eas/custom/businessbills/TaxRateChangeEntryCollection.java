package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TaxRateChangeEntryCollection extends AbstractObjectCollection 
{
    public TaxRateChangeEntryCollection()
    {
        super(TaxRateChangeEntryInfo.class);
    }
    public boolean add(TaxRateChangeEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TaxRateChangeEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TaxRateChangeEntryInfo item)
    {
        return removeObject(item);
    }
    public TaxRateChangeEntryInfo get(int index)
    {
        return(TaxRateChangeEntryInfo)getObject(index);
    }
    public TaxRateChangeEntryInfo get(Object key)
    {
        return(TaxRateChangeEntryInfo)getObject(key);
    }
    public void set(int index, TaxRateChangeEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TaxRateChangeEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TaxRateChangeEntryInfo item)
    {
        return super.indexOf(item);
    }
}