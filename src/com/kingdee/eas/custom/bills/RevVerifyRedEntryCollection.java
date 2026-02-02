package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RevVerifyRedEntryCollection extends AbstractObjectCollection 
{
    public RevVerifyRedEntryCollection()
    {
        super(RevVerifyRedEntryInfo.class);
    }
    public boolean add(RevVerifyRedEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RevVerifyRedEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RevVerifyRedEntryInfo item)
    {
        return removeObject(item);
    }
    public RevVerifyRedEntryInfo get(int index)
    {
        return(RevVerifyRedEntryInfo)getObject(index);
    }
    public RevVerifyRedEntryInfo get(Object key)
    {
        return(RevVerifyRedEntryInfo)getObject(key);
    }
    public void set(int index, RevVerifyRedEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RevVerifyRedEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RevVerifyRedEntryInfo item)
    {
        return super.indexOf(item);
    }
}