package com.kingdee.eas.custom.commonutil.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class WSIPVisitScheduleCollection extends AbstractObjectCollection 
{
    public WSIPVisitScheduleCollection()
    {
        super(WSIPVisitScheduleInfo.class);
    }
    public boolean add(WSIPVisitScheduleInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(WSIPVisitScheduleCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(WSIPVisitScheduleInfo item)
    {
        return removeObject(item);
    }
    public WSIPVisitScheduleInfo get(int index)
    {
        return(WSIPVisitScheduleInfo)getObject(index);
    }
    public WSIPVisitScheduleInfo get(Object key)
    {
        return(WSIPVisitScheduleInfo)getObject(key);
    }
    public void set(int index, WSIPVisitScheduleInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(WSIPVisitScheduleInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(WSIPVisitScheduleInfo item)
    {
        return super.indexOf(item);
    }
}