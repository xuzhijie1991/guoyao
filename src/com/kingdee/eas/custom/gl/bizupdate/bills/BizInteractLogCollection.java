package com.kingdee.eas.custom.gl.bizupdate.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizInteractLogCollection extends AbstractObjectCollection 
{
    public BizInteractLogCollection()
    {
        super(BizInteractLogInfo.class);
    }
    public boolean add(BizInteractLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizInteractLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizInteractLogInfo item)
    {
        return removeObject(item);
    }
    public BizInteractLogInfo get(int index)
    {
        return(BizInteractLogInfo)getObject(index);
    }
    public BizInteractLogInfo get(Object key)
    {
        return(BizInteractLogInfo)getObject(key);
    }
    public void set(int index, BizInteractLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizInteractLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizInteractLogInfo item)
    {
        return super.indexOf(item);
    }
}