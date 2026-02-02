package com.kingdee.eas.custom.budgetmanaement.basicdata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ShareProportionCollection extends AbstractObjectCollection 
{
    public ShareProportionCollection()
    {
        super(ShareProportionInfo.class);
    }
    public boolean add(ShareProportionInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ShareProportionCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ShareProportionInfo item)
    {
        return removeObject(item);
    }
    public ShareProportionInfo get(int index)
    {
        return(ShareProportionInfo)getObject(index);
    }
    public ShareProportionInfo get(Object key)
    {
        return(ShareProportionInfo)getObject(key);
    }
    public void set(int index, ShareProportionInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ShareProportionInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ShareProportionInfo item)
    {
        return super.indexOf(item);
    }
}