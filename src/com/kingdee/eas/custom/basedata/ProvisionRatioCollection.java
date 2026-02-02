package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ProvisionRatioCollection extends AbstractObjectCollection 
{
    public ProvisionRatioCollection()
    {
        super(ProvisionRatioInfo.class);
    }
    public boolean add(ProvisionRatioInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ProvisionRatioCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ProvisionRatioInfo item)
    {
        return removeObject(item);
    }
    public ProvisionRatioInfo get(int index)
    {
        return(ProvisionRatioInfo)getObject(index);
    }
    public ProvisionRatioInfo get(Object key)
    {
        return(ProvisionRatioInfo)getObject(key);
    }
    public void set(int index, ProvisionRatioInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ProvisionRatioInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ProvisionRatioInfo item)
    {
        return super.indexOf(item);
    }
}