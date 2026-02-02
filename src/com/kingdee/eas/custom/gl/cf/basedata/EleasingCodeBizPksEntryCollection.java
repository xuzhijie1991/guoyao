package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class EleasingCodeBizPksEntryCollection extends AbstractObjectCollection 
{
    public EleasingCodeBizPksEntryCollection()
    {
        super(EleasingCodeBizPksEntryInfo.class);
    }
    public boolean add(EleasingCodeBizPksEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(EleasingCodeBizPksEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(EleasingCodeBizPksEntryInfo item)
    {
        return removeObject(item);
    }
    public EleasingCodeBizPksEntryInfo get(int index)
    {
        return(EleasingCodeBizPksEntryInfo)getObject(index);
    }
    public EleasingCodeBizPksEntryInfo get(Object key)
    {
        return(EleasingCodeBizPksEntryInfo)getObject(key);
    }
    public void set(int index, EleasingCodeBizPksEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(EleasingCodeBizPksEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(EleasingCodeBizPksEntryInfo item)
    {
        return super.indexOf(item);
    }
}