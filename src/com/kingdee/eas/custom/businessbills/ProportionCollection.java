package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ProportionCollection extends AbstractObjectCollection 
{
    public ProportionCollection()
    {
        super(ProportionInfo.class);
    }
    public boolean add(ProportionInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ProportionCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ProportionInfo item)
    {
        return removeObject(item);
    }
    public ProportionInfo get(int index)
    {
        return(ProportionInfo)getObject(index);
    }
    public ProportionInfo get(Object key)
    {
        return(ProportionInfo)getObject(key);
    }
    public void set(int index, ProportionInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ProportionInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ProportionInfo item)
    {
        return super.indexOf(item);
    }
}