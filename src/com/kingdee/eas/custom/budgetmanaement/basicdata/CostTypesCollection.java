package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CostTypesCollection extends AbstractObjectCollection 
{
    public CostTypesCollection()
    {
        super(CostTypesInfo.class);
    }
    public boolean add(CostTypesInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CostTypesCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CostTypesInfo item)
    {
        return removeObject(item);
    }
    public CostTypesInfo get(int index)
    {
        return(CostTypesInfo)getObject(index);
    }
    public CostTypesInfo get(Object key)
    {
        return(CostTypesInfo)getObject(key);
    }
    public void set(int index, CostTypesInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CostTypesInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CostTypesInfo item)
    {
        return super.indexOf(item);
    }
}