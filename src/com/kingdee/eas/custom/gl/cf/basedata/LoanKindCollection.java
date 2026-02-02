package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class LoanKindCollection extends AbstractObjectCollection 
{
    public LoanKindCollection()
    {
        super(LoanKindInfo.class);
    }
    public boolean add(LoanKindInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(LoanKindCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(LoanKindInfo item)
    {
        return removeObject(item);
    }
    public LoanKindInfo get(int index)
    {
        return(LoanKindInfo)getObject(index);
    }
    public LoanKindInfo get(Object key)
    {
        return(LoanKindInfo)getObject(key);
    }
    public void set(int index, LoanKindInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(LoanKindInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(LoanKindInfo item)
    {
        return super.indexOf(item);
    }
}