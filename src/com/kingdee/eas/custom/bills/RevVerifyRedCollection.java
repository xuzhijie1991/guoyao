package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RevVerifyRedCollection extends AbstractObjectCollection 
{
    public RevVerifyRedCollection()
    {
        super(RevVerifyRedInfo.class);
    }
    public boolean add(RevVerifyRedInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RevVerifyRedCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RevVerifyRedInfo item)
    {
        return removeObject(item);
    }
    public RevVerifyRedInfo get(int index)
    {
        return(RevVerifyRedInfo)getObject(index);
    }
    public RevVerifyRedInfo get(Object key)
    {
        return(RevVerifyRedInfo)getObject(key);
    }
    public void set(int index, RevVerifyRedInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RevVerifyRedInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RevVerifyRedInfo item)
    {
        return super.indexOf(item);
    }
}