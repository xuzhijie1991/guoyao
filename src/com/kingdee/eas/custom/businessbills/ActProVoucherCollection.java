package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ActProVoucherCollection extends AbstractObjectCollection 
{
    public ActProVoucherCollection()
    {
        super(ActProVoucherInfo.class);
    }
    public boolean add(ActProVoucherInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ActProVoucherCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ActProVoucherInfo item)
    {
        return removeObject(item);
    }
    public ActProVoucherInfo get(int index)
    {
        return(ActProVoucherInfo)getObject(index);
    }
    public ActProVoucherInfo get(Object key)
    {
        return(ActProVoucherInfo)getObject(key);
    }
    public void set(int index, ActProVoucherInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ActProVoucherInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ActProVoucherInfo item)
    {
        return super.indexOf(item);
    }
}