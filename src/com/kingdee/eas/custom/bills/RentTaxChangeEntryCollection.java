package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RentTaxChangeEntryCollection extends AbstractObjectCollection 
{
    public RentTaxChangeEntryCollection()
    {
        super(RentTaxChangeEntryInfo.class);
    }
    public boolean add(RentTaxChangeEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RentTaxChangeEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RentTaxChangeEntryInfo item)
    {
        return removeObject(item);
    }
    public RentTaxChangeEntryInfo get(int index)
    {
        return(RentTaxChangeEntryInfo)getObject(index);
    }
    public RentTaxChangeEntryInfo get(Object key)
    {
        return(RentTaxChangeEntryInfo)getObject(key);
    }
    public void set(int index, RentTaxChangeEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RentTaxChangeEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RentTaxChangeEntryInfo item)
    {
        return super.indexOf(item);
    }
}