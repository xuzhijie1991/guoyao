package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TaxRateCollection extends AbstractObjectCollection 
{
    public TaxRateCollection()
    {
        super(TaxRateInfo.class);
    }
    public boolean add(TaxRateInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TaxRateCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TaxRateInfo item)
    {
        return removeObject(item);
    }
    public TaxRateInfo get(int index)
    {
        return(TaxRateInfo)getObject(index);
    }
    public TaxRateInfo get(Object key)
    {
        return(TaxRateInfo)getObject(key);
    }
    public void set(int index, TaxRateInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TaxRateInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TaxRateInfo item)
    {
        return super.indexOf(item);
    }
}