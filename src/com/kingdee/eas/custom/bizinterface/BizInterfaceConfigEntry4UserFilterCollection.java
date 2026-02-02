package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizInterfaceConfigEntry4UserFilterCollection extends AbstractObjectCollection 
{
    public BizInterfaceConfigEntry4UserFilterCollection()
    {
        super(BizInterfaceConfigEntry4UserFilterInfo.class);
    }
    public boolean add(BizInterfaceConfigEntry4UserFilterInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizInterfaceConfigEntry4UserFilterCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizInterfaceConfigEntry4UserFilterInfo item)
    {
        return removeObject(item);
    }
    public BizInterfaceConfigEntry4UserFilterInfo get(int index)
    {
        return(BizInterfaceConfigEntry4UserFilterInfo)getObject(index);
    }
    public BizInterfaceConfigEntry4UserFilterInfo get(Object key)
    {
        return(BizInterfaceConfigEntry4UserFilterInfo)getObject(key);
    }
    public void set(int index, BizInterfaceConfigEntry4UserFilterInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizInterfaceConfigEntry4UserFilterInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizInterfaceConfigEntry4UserFilterInfo item)
    {
        return super.indexOf(item);
    }
}