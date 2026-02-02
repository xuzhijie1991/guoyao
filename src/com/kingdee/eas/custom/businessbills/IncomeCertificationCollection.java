package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeCertificationCollection extends AbstractObjectCollection 
{
    public IncomeCertificationCollection()
    {
        super(IncomeCertificationInfo.class);
    }
    public boolean add(IncomeCertificationInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeCertificationCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeCertificationInfo item)
    {
        return removeObject(item);
    }
    public IncomeCertificationInfo get(int index)
    {
        return(IncomeCertificationInfo)getObject(index);
    }
    public IncomeCertificationInfo get(Object key)
    {
        return(IncomeCertificationInfo)getObject(key);
    }
    public void set(int index, IncomeCertificationInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeCertificationInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeCertificationInfo item)
    {
        return super.indexOf(item);
    }
}