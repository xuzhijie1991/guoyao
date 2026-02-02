package com.kingdee.eas.custom.businessbills.lpr;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class DetialLPRCollection extends AbstractObjectCollection 
{
    public DetialLPRCollection()
    {
        super(DetialLPRInfo.class);
    }
    public boolean add(DetialLPRInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(DetialLPRCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(DetialLPRInfo item)
    {
        return removeObject(item);
    }
    public DetialLPRInfo get(int index)
    {
        return(DetialLPRInfo)getObject(index);
    }
    public DetialLPRInfo get(Object key)
    {
        return(DetialLPRInfo)getObject(key);
    }
    public void set(int index, DetialLPRInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(DetialLPRInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(DetialLPRInfo item)
    {
        return super.indexOf(item);
    }
}