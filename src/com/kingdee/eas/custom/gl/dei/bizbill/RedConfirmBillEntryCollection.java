package com.kingdee.eas.custom.gl.dei.bizbill;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class RedConfirmBillEntryCollection extends AbstractObjectCollection 
{
    public RedConfirmBillEntryCollection()
    {
        super(RedConfirmBillEntryInfo.class);
    }
    public boolean add(RedConfirmBillEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(RedConfirmBillEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(RedConfirmBillEntryInfo item)
    {
        return removeObject(item);
    }
    public RedConfirmBillEntryInfo get(int index)
    {
        return(RedConfirmBillEntryInfo)getObject(index);
    }
    public RedConfirmBillEntryInfo get(Object key)
    {
        return(RedConfirmBillEntryInfo)getObject(key);
    }
    public void set(int index, RedConfirmBillEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(RedConfirmBillEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(RedConfirmBillEntryInfo item)
    {
        return super.indexOf(item);
    }
}