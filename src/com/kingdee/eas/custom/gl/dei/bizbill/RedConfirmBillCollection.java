package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RedConfirmBillCollection extends AbstractObjectCollection 
{
    public RedConfirmBillCollection()
    {
        super(RedConfirmBillInfo.class);
    }
    public boolean add(RedConfirmBillInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RedConfirmBillCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RedConfirmBillInfo item)
    {
        return removeObject(item);
    }
    public RedConfirmBillInfo get(int index)
    {
        return(RedConfirmBillInfo)getObject(index);
    }
    public RedConfirmBillInfo get(Object key)
    {
        return(RedConfirmBillInfo)getObject(key);
    }
    public void set(int index, RedConfirmBillInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RedConfirmBillInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RedConfirmBillInfo item)
    {
        return super.indexOf(item);
    }
}