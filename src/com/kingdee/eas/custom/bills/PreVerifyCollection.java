package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PreVerifyCollection extends AbstractObjectCollection 
{
    public PreVerifyCollection()
    {
        super(PreVerifyInfo.class);
    }
    public boolean add(PreVerifyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PreVerifyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PreVerifyInfo item)
    {
        return removeObject(item);
    }
    public PreVerifyInfo get(int index)
    {
        return(PreVerifyInfo)getObject(index);
    }
    public PreVerifyInfo get(Object key)
    {
        return(PreVerifyInfo)getObject(key);
    }
    public void set(int index, PreVerifyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PreVerifyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PreVerifyInfo item)
    {
        return super.indexOf(item);
    }
}