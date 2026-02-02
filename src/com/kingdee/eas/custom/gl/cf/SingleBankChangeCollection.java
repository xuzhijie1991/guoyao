package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SingleBankChangeCollection extends AbstractObjectCollection 
{
    public SingleBankChangeCollection()
    {
        super(SingleBankChangeInfo.class);
    }
    public boolean add(SingleBankChangeInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SingleBankChangeCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SingleBankChangeInfo item)
    {
        return removeObject(item);
    }
    public SingleBankChangeInfo get(int index)
    {
        return(SingleBankChangeInfo)getObject(index);
    }
    public SingleBankChangeInfo get(Object key)
    {
        return(SingleBankChangeInfo)getObject(key);
    }
    public void set(int index, SingleBankChangeInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SingleBankChangeInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SingleBankChangeInfo item)
    {
        return super.indexOf(item);
    }
}