package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizPeriodSigleWayCollection extends AbstractObjectCollection 
{
    public BizPeriodSigleWayCollection()
    {
        super(BizPeriodSigleWayInfo.class);
    }
    public boolean add(BizPeriodSigleWayInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizPeriodSigleWayCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizPeriodSigleWayInfo item)
    {
        return removeObject(item);
    }
    public BizPeriodSigleWayInfo get(int index)
    {
        return(BizPeriodSigleWayInfo)getObject(index);
    }
    public BizPeriodSigleWayInfo get(Object key)
    {
        return(BizPeriodSigleWayInfo)getObject(key);
    }
    public void set(int index, BizPeriodSigleWayInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizPeriodSigleWayInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizPeriodSigleWayInfo item)
    {
        return super.indexOf(item);
    }
}