package com.kingdee.eas.custom.gl.dei.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ParamsConfigCollection extends AbstractObjectCollection 
{
    public ParamsConfigCollection()
    {
        super(ParamsConfigInfo.class);
    }
    public boolean add(ParamsConfigInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ParamsConfigCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ParamsConfigInfo item)
    {
        return removeObject(item);
    }
    public ParamsConfigInfo get(int index)
    {
        return(ParamsConfigInfo)getObject(index);
    }
    public ParamsConfigInfo get(Object key)
    {
        return(ParamsConfigInfo)getObject(key);
    }
    public void set(int index, ParamsConfigInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ParamsConfigInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ParamsConfigInfo item)
    {
        return super.indexOf(item);
    }
}