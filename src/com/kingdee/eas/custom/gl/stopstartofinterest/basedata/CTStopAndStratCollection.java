package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CTStopAndStratCollection extends AbstractObjectCollection 
{
    public CTStopAndStratCollection()
    {
        super(CTStopAndStratInfo.class);
    }
    public boolean add(CTStopAndStratInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CTStopAndStratCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CTStopAndStratInfo item)
    {
        return removeObject(item);
    }
    public CTStopAndStratInfo get(int index)
    {
        return(CTStopAndStratInfo)getObject(index);
    }
    public CTStopAndStratInfo get(Object key)
    {
        return(CTStopAndStratInfo)getObject(key);
    }
    public void set(int index, CTStopAndStratInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CTStopAndStratInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CTStopAndStratInfo item)
    {
        return super.indexOf(item);
    }
}