package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PreVerifyRedCollection extends AbstractObjectCollection 
{
    public PreVerifyRedCollection()
    {
        super(PreVerifyRedInfo.class);
    }
    public boolean add(PreVerifyRedInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PreVerifyRedCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PreVerifyRedInfo item)
    {
        return removeObject(item);
    }
    public PreVerifyRedInfo get(int index)
    {
        return(PreVerifyRedInfo)getObject(index);
    }
    public PreVerifyRedInfo get(Object key)
    {
        return(PreVerifyRedInfo)getObject(key);
    }
    public void set(int index, PreVerifyRedInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PreVerifyRedInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PreVerifyRedInfo item)
    {
        return super.indexOf(item);
    }
}