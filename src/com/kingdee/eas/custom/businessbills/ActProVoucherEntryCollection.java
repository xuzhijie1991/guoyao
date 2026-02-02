package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ActProVoucherEntryCollection extends AbstractObjectCollection 
{
    public ActProVoucherEntryCollection()
    {
        super(ActProVoucherEntryInfo.class);
    }
    public boolean add(ActProVoucherEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ActProVoucherEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ActProVoucherEntryInfo item)
    {
        return removeObject(item);
    }
    public ActProVoucherEntryInfo get(int index)
    {
        return(ActProVoucherEntryInfo)getObject(index);
    }
    public ActProVoucherEntryInfo get(Object key)
    {
        return(ActProVoucherEntryInfo)getObject(key);
    }
    public void set(int index, ActProVoucherEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ActProVoucherEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ActProVoucherEntryInfo item)
    {
        return super.indexOf(item);
    }
}