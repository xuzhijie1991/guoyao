package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class BankAccountCollection extends AbstractObjectCollection 
{
    public BankAccountCollection()
    {
        super(BankAccountInfo.class);
    }
    public boolean add(BankAccountInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(BankAccountCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(BankAccountInfo item)
    {
        return removeObject(item);
    }
    public BankAccountInfo get(int index)
    {
        return(BankAccountInfo)getObject(index);
    }
    public BankAccountInfo get(Object key)
    {
        return(BankAccountInfo)getObject(key);
    }
    public void set(int index, BankAccountInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(BankAccountInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(BankAccountInfo item)
    {
        return super.indexOf(item);
    }
}