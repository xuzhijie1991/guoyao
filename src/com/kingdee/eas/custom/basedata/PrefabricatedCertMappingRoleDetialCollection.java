package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PrefabricatedCertMappingRoleDetialCollection extends AbstractObjectCollection 
{
    public PrefabricatedCertMappingRoleDetialCollection()
    {
        super(PrefabricatedCertMappingRoleDetialInfo.class);
    }
    public boolean add(PrefabricatedCertMappingRoleDetialInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PrefabricatedCertMappingRoleDetialCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PrefabricatedCertMappingRoleDetialInfo item)
    {
        return removeObject(item);
    }
    public PrefabricatedCertMappingRoleDetialInfo get(int index)
    {
        return(PrefabricatedCertMappingRoleDetialInfo)getObject(index);
    }
    public PrefabricatedCertMappingRoleDetialInfo get(Object key)
    {
        return(PrefabricatedCertMappingRoleDetialInfo)getObject(key);
    }
    public void set(int index, PrefabricatedCertMappingRoleDetialInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PrefabricatedCertMappingRoleDetialInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PrefabricatedCertMappingRoleDetialInfo item)
    {
        return super.indexOf(item);
    }
}