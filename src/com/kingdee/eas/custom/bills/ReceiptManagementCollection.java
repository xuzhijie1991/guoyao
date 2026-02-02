package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReceiptManagementCollection extends AbstractObjectCollection 
{
    public ReceiptManagementCollection()
    {
        super(ReceiptManagementInfo.class);
    }
    public boolean add(ReceiptManagementInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReceiptManagementCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReceiptManagementInfo item)
    {
        return removeObject(item);
    }
    public ReceiptManagementInfo get(int index)
    {
        return(ReceiptManagementInfo)getObject(index);
    }
    public ReceiptManagementInfo get(Object key)
    {
        return(ReceiptManagementInfo)getObject(key);
    }
    public void set(int index, ReceiptManagementInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReceiptManagementInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReceiptManagementInfo item)
    {
        return super.indexOf(item);
    }
}