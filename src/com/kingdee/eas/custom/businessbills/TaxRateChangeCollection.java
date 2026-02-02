package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TaxRateChangeCollection extends AbstractObjectCollection 
{
    public TaxRateChangeCollection()
    {
        super(TaxRateChangeInfo.class);
    }
    public boolean add(TaxRateChangeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TaxRateChangeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TaxRateChangeInfo item)
    {
        return removeObject(item);
    }
    public TaxRateChangeInfo get(int index)
    {
        return(TaxRateChangeInfo)getObject(index);
    }
    public TaxRateChangeInfo get(Object key)
    {
        return(TaxRateChangeInfo)getObject(key);
    }
    public void set(int index, TaxRateChangeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TaxRateChangeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TaxRateChangeInfo item)
    {
        return super.indexOf(item);
    }
}