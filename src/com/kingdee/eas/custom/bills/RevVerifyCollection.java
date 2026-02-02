package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RevVerifyCollection extends AbstractObjectCollection 
{
    public RevVerifyCollection()
    {
        super(RevVerifyInfo.class);
    }
    public boolean add(RevVerifyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RevVerifyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RevVerifyInfo item)
    {
        return removeObject(item);
    }
    public RevVerifyInfo get(int index)
    {
        return(RevVerifyInfo)getObject(index);
    }
    public RevVerifyInfo get(Object key)
    {
        return(RevVerifyInfo)getObject(key);
    }
    public void set(int index, RevVerifyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RevVerifyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RevVerifyInfo item)
    {
        return super.indexOf(item);
    }
}