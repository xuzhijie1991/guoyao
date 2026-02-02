package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeCertificationEntryCollection extends AbstractObjectCollection 
{
    public IncomeCertificationEntryCollection()
    {
        super(IncomeCertificationEntryInfo.class);
    }
    public boolean add(IncomeCertificationEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeCertificationEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeCertificationEntryInfo item)
    {
        return removeObject(item);
    }
    public IncomeCertificationEntryInfo get(int index)
    {
        return(IncomeCertificationEntryInfo)getObject(index);
    }
    public IncomeCertificationEntryInfo get(Object key)
    {
        return(IncomeCertificationEntryInfo)getObject(key);
    }
    public void set(int index, IncomeCertificationEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeCertificationEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeCertificationEntryInfo item)
    {
        return super.indexOf(item);
    }
}