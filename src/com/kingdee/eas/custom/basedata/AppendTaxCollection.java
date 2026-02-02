package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AppendTaxCollection extends AbstractObjectCollection 
{
    public AppendTaxCollection()
    {
        super(AppendTaxInfo.class);
    }
    public boolean add(AppendTaxInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AppendTaxCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AppendTaxInfo item)
    {
        return removeObject(item);
    }
    public AppendTaxInfo get(int index)
    {
        return(AppendTaxInfo)getObject(index);
    }
    public AppendTaxInfo get(Object key)
    {
        return(AppendTaxInfo)getObject(key);
    }
    public void set(int index, AppendTaxInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AppendTaxInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AppendTaxInfo item)
    {
        return super.indexOf(item);
    }
}