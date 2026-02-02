package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class PayComfirmEntryCollection extends AbstractObjectCollection 
{
    public PayComfirmEntryCollection()
    {
        super(PayComfirmEntryInfo.class);
    }
    public boolean add(PayComfirmEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(PayComfirmEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(PayComfirmEntryInfo item)
    {
        return removeObject(item);
    }
    public PayComfirmEntryInfo get(int index)
    {
        return(PayComfirmEntryInfo)getObject(index);
    }
    public PayComfirmEntryInfo get(Object key)
    {
        return(PayComfirmEntryInfo)getObject(key);
    }
    public void set(int index, PayComfirmEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(PayComfirmEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(PayComfirmEntryInfo item)
    {
        return super.indexOf(item);
    }
}