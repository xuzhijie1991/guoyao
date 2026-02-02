package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CreatorAutoSumitConfigCollection extends AbstractObjectCollection 
{
    public CreatorAutoSumitConfigCollection()
    {
        super(CreatorAutoSumitConfigInfo.class);
    }
    public boolean add(CreatorAutoSumitConfigInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CreatorAutoSumitConfigCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CreatorAutoSumitConfigInfo item)
    {
        return removeObject(item);
    }
    public CreatorAutoSumitConfigInfo get(int index)
    {
        return(CreatorAutoSumitConfigInfo)getObject(index);
    }
    public CreatorAutoSumitConfigInfo get(Object key)
    {
        return(CreatorAutoSumitConfigInfo)getObject(key);
    }
    public void set(int index, CreatorAutoSumitConfigInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CreatorAutoSumitConfigInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CreatorAutoSumitConfigInfo item)
    {
        return super.indexOf(item);
    }
}