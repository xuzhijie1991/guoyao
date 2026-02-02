package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RepayCapitalAndInterestCollection extends AbstractObjectCollection 
{
    public RepayCapitalAndInterestCollection()
    {
        super(RepayCapitalAndInterestInfo.class);
    }
    public boolean add(RepayCapitalAndInterestInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RepayCapitalAndInterestCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RepayCapitalAndInterestInfo item)
    {
        return removeObject(item);
    }
    public RepayCapitalAndInterestInfo get(int index)
    {
        return(RepayCapitalAndInterestInfo)getObject(index);
    }
    public RepayCapitalAndInterestInfo get(Object key)
    {
        return(RepayCapitalAndInterestInfo)getObject(key);
    }
    public void set(int index, RepayCapitalAndInterestInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RepayCapitalAndInterestInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RepayCapitalAndInterestInfo item)
    {
        return super.indexOf(item);
    }
}