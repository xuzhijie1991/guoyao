package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class EleasingCodeBizPksCollection extends AbstractObjectCollection 
{
    public EleasingCodeBizPksCollection()
    {
        super(EleasingCodeBizPksInfo.class);
    }
    public boolean add(EleasingCodeBizPksInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(EleasingCodeBizPksCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(EleasingCodeBizPksInfo item)
    {
        return removeObject(item);
    }
    public EleasingCodeBizPksInfo get(int index)
    {
        return(EleasingCodeBizPksInfo)getObject(index);
    }
    public EleasingCodeBizPksInfo get(Object key)
    {
        return(EleasingCodeBizPksInfo)getObject(key);
    }
    public void set(int index, EleasingCodeBizPksInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(EleasingCodeBizPksInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(EleasingCodeBizPksInfo item)
    {
        return super.indexOf(item);
    }
}