package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizMethodCollection extends AbstractObjectCollection 
{
    public BizMethodCollection()
    {
        super(BizMethodInfo.class);
    }
    public boolean add(BizMethodInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizMethodCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizMethodInfo item)
    {
        return removeObject(item);
    }
    public BizMethodInfo get(int index)
    {
        return(BizMethodInfo)getObject(index);
    }
    public BizMethodInfo get(Object key)
    {
        return(BizMethodInfo)getObject(key);
    }
    public void set(int index, BizMethodInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizMethodInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizMethodInfo item)
    {
        return super.indexOf(item);
    }
}