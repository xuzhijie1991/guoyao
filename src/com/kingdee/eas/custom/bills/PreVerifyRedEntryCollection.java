package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PreVerifyRedEntryCollection extends AbstractObjectCollection 
{
    public PreVerifyRedEntryCollection()
    {
        super(PreVerifyRedEntryInfo.class);
    }
    public boolean add(PreVerifyRedEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PreVerifyRedEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PreVerifyRedEntryInfo item)
    {
        return removeObject(item);
    }
    public PreVerifyRedEntryInfo get(int index)
    {
        return(PreVerifyRedEntryInfo)getObject(index);
    }
    public PreVerifyRedEntryInfo get(Object key)
    {
        return(PreVerifyRedEntryInfo)getObject(key);
    }
    public void set(int index, PreVerifyRedEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PreVerifyRedEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PreVerifyRedEntryInfo item)
    {
        return super.indexOf(item);
    }
}