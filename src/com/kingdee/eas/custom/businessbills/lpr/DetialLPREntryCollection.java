package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DetialLPREntryCollection extends AbstractObjectCollection 
{
    public DetialLPREntryCollection()
    {
        super(DetialLPREntryInfo.class);
    }
    public boolean add(DetialLPREntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DetialLPREntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DetialLPREntryInfo item)
    {
        return removeObject(item);
    }
    public DetialLPREntryInfo get(int index)
    {
        return(DetialLPREntryInfo)getObject(index);
    }
    public DetialLPREntryInfo get(Object key)
    {
        return(DetialLPREntryInfo)getObject(key);
    }
    public void set(int index, DetialLPREntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DetialLPREntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DetialLPREntryInfo item)
    {
        return super.indexOf(item);
    }
}