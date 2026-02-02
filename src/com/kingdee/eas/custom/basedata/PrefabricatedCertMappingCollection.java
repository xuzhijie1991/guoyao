package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PrefabricatedCertMappingCollection extends AbstractObjectCollection 
{
    public PrefabricatedCertMappingCollection()
    {
        super(PrefabricatedCertMappingInfo.class);
    }
    public boolean add(PrefabricatedCertMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PrefabricatedCertMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PrefabricatedCertMappingInfo item)
    {
        return removeObject(item);
    }
    public PrefabricatedCertMappingInfo get(int index)
    {
        return(PrefabricatedCertMappingInfo)getObject(index);
    }
    public PrefabricatedCertMappingInfo get(Object key)
    {
        return(PrefabricatedCertMappingInfo)getObject(key);
    }
    public void set(int index, PrefabricatedCertMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PrefabricatedCertMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PrefabricatedCertMappingInfo item)
    {
        return super.indexOf(item);
    }
}