package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterestCalLogCollection extends AbstractObjectCollection 
{
    public InterestCalLogCollection()
    {
        super(InterestCalLogInfo.class);
    }
    public boolean add(InterestCalLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterestCalLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterestCalLogInfo item)
    {
        return removeObject(item);
    }
    public InterestCalLogInfo get(int index)
    {
        return(InterestCalLogInfo)getObject(index);
    }
    public InterestCalLogInfo get(Object key)
    {
        return(InterestCalLogInfo)getObject(key);
    }
    public void set(int index, InterestCalLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterestCalLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterestCalLogInfo item)
    {
        return super.indexOf(item);
    }
}