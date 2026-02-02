package com.kingdee.eas.custom.bizinterface;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BizInterfaceConfigCollection extends AbstractObjectCollection 
{
    public BizInterfaceConfigCollection()
    {
        super(BizInterfaceConfigInfo.class);
    }
    public boolean add(BizInterfaceConfigInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BizInterfaceConfigCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BizInterfaceConfigInfo item)
    {
        return removeObject(item);
    }
    public BizInterfaceConfigInfo get(int index)
    {
        return(BizInterfaceConfigInfo)getObject(index);
    }
    public BizInterfaceConfigInfo get(Object key)
    {
        return(BizInterfaceConfigInfo)getObject(key);
    }
    public void set(int index, BizInterfaceConfigInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BizInterfaceConfigInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BizInterfaceConfigInfo item)
    {
        return super.indexOf(item);
    }
}