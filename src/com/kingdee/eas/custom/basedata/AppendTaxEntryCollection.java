package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AppendTaxEntryCollection extends AbstractObjectCollection 
{
    public AppendTaxEntryCollection()
    {
        super(AppendTaxEntryInfo.class);
    }
    public boolean add(AppendTaxEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AppendTaxEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AppendTaxEntryInfo item)
    {
        return removeObject(item);
    }
    public AppendTaxEntryInfo get(int index)
    {
        return(AppendTaxEntryInfo)getObject(index);
    }
    public AppendTaxEntryInfo get(Object key)
    {
        return(AppendTaxEntryInfo)getObject(key);
    }
    public void set(int index, AppendTaxEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AppendTaxEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AppendTaxEntryInfo item)
    {
        return super.indexOf(item);
    }
}