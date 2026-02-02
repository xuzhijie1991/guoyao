package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizInterfaceConfigEntry4FilterCollection extends AbstractObjectCollection 
{
    public BizInterfaceConfigEntry4FilterCollection()
    {
        super(BizInterfaceConfigEntry4FilterInfo.class);
    }
    public boolean add(BizInterfaceConfigEntry4FilterInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizInterfaceConfigEntry4FilterCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizInterfaceConfigEntry4FilterInfo item)
    {
        return removeObject(item);
    }
    public BizInterfaceConfigEntry4FilterInfo get(int index)
    {
        return(BizInterfaceConfigEntry4FilterInfo)getObject(index);
    }
    public BizInterfaceConfigEntry4FilterInfo get(Object key)
    {
        return(BizInterfaceConfigEntry4FilterInfo)getObject(key);
    }
    public void set(int index, BizInterfaceConfigEntry4FilterInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizInterfaceConfigEntry4FilterInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizInterfaceConfigEntry4FilterInfo item)
    {
        return super.indexOf(item);
    }
}