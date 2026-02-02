package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RentTaxChangeCollection extends AbstractObjectCollection 
{
    public RentTaxChangeCollection()
    {
        super(RentTaxChangeInfo.class);
    }
    public boolean add(RentTaxChangeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RentTaxChangeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RentTaxChangeInfo item)
    {
        return removeObject(item);
    }
    public RentTaxChangeInfo get(int index)
    {
        return(RentTaxChangeInfo)getObject(index);
    }
    public RentTaxChangeInfo get(Object key)
    {
        return(RentTaxChangeInfo)getObject(key);
    }
    public void set(int index, RentTaxChangeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RentTaxChangeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RentTaxChangeInfo item)
    {
        return super.indexOf(item);
    }
}