package com.kingdee.eas.custom.gl.ebd.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class InterfaceFieldMappingCollection extends AbstractObjectCollection 
{
    public InterfaceFieldMappingCollection()
    {
        super(InterfaceFieldMappingInfo.class);
    }
    public boolean add(InterfaceFieldMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(InterfaceFieldMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(InterfaceFieldMappingInfo item)
    {
        return removeObject(item);
    }
    public InterfaceFieldMappingInfo get(int index)
    {
        return(InterfaceFieldMappingInfo)getObject(index);
    }
    public InterfaceFieldMappingInfo get(Object key)
    {
        return(InterfaceFieldMappingInfo)getObject(key);
    }
    public void set(int index, InterfaceFieldMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(InterfaceFieldMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(InterfaceFieldMappingInfo item)
    {
        return super.indexOf(item);
    }
}