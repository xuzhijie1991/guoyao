package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RebateShareCollection extends AbstractObjectCollection 
{
    public RebateShareCollection()
    {
        super(RebateShareInfo.class);
    }
    public boolean add(RebateShareInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RebateShareCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RebateShareInfo item)
    {
        return removeObject(item);
    }
    public RebateShareInfo get(int index)
    {
        return(RebateShareInfo)getObject(index);
    }
    public RebateShareInfo get(Object key)
    {
        return(RebateShareInfo)getObject(key);
    }
    public void set(int index, RebateShareInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RebateShareInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RebateShareInfo item)
    {
        return super.indexOf(item);
    }
}