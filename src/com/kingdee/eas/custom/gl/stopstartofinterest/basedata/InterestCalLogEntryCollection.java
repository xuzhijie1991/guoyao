package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterestCalLogEntryCollection extends AbstractObjectCollection 
{
    public InterestCalLogEntryCollection()
    {
        super(InterestCalLogEntryInfo.class);
    }
    public boolean add(InterestCalLogEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterestCalLogEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterestCalLogEntryInfo item)
    {
        return removeObject(item);
    }
    public InterestCalLogEntryInfo get(int index)
    {
        return(InterestCalLogEntryInfo)getObject(index);
    }
    public InterestCalLogEntryInfo get(Object key)
    {
        return(InterestCalLogEntryInfo)getObject(key);
    }
    public void set(int index, InterestCalLogEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterestCalLogEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterestCalLogEntryInfo item)
    {
        return super.indexOf(item);
    }
}