package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SettlementTypeCollection extends AbstractObjectCollection 
{
    public SettlementTypeCollection()
    {
        super(SettlementTypeInfo.class);
    }
    public boolean add(SettlementTypeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SettlementTypeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SettlementTypeInfo item)
    {
        return removeObject(item);
    }
    public SettlementTypeInfo get(int index)
    {
        return(SettlementTypeInfo)getObject(index);
    }
    public SettlementTypeInfo get(Object key)
    {
        return(SettlementTypeInfo)getObject(key);
    }
    public void set(int index, SettlementTypeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SettlementTypeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SettlementTypeInfo item)
    {
        return super.indexOf(item);
    }
}