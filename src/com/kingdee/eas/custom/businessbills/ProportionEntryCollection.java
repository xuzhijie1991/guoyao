package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ProportionEntryCollection extends AbstractObjectCollection 
{
    public ProportionEntryCollection()
    {
        super(ProportionEntryInfo.class);
    }
    public boolean add(ProportionEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ProportionEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ProportionEntryInfo item)
    {
        return removeObject(item);
    }
    public ProportionEntryInfo get(int index)
    {
        return(ProportionEntryInfo)getObject(index);
    }
    public ProportionEntryInfo get(Object key)
    {
        return(ProportionEntryInfo)getObject(key);
    }
    public void set(int index, ProportionEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ProportionEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ProportionEntryInfo item)
    {
        return super.indexOf(item);
    }
}