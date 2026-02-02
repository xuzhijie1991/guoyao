package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class QuotaLimitCollection extends AbstractObjectCollection 
{
    public QuotaLimitCollection()
    {
        super(QuotaLimitInfo.class);
    }
    public boolean add(QuotaLimitInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(QuotaLimitCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(QuotaLimitInfo item)
    {
        return removeObject(item);
    }
    public QuotaLimitInfo get(int index)
    {
        return(QuotaLimitInfo)getObject(index);
    }
    public QuotaLimitInfo get(Object key)
    {
        return(QuotaLimitInfo)getObject(key);
    }
    public void set(int index, QuotaLimitInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(QuotaLimitInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(QuotaLimitInfo item)
    {
        return super.indexOf(item);
    }
}