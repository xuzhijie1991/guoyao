package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BasAssChangeTaxCollection extends AbstractObjectCollection 
{
    public BasAssChangeTaxCollection()
    {
        super(BasAssChangeTaxInfo.class);
    }
    public boolean add(BasAssChangeTaxInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BasAssChangeTaxCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BasAssChangeTaxInfo item)
    {
        return removeObject(item);
    }
    public BasAssChangeTaxInfo get(int index)
    {
        return(BasAssChangeTaxInfo)getObject(index);
    }
    public BasAssChangeTaxInfo get(Object key)
    {
        return(BasAssChangeTaxInfo)getObject(key);
    }
    public void set(int index, BasAssChangeTaxInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BasAssChangeTaxInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BasAssChangeTaxInfo item)
    {
        return super.indexOf(item);
    }
}