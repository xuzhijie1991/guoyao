package com.kingdee.eas.custom.bills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReceiptManagementEntryCollection extends AbstractObjectCollection 
{
    public ReceiptManagementEntryCollection()
    {
        super(ReceiptManagementEntryInfo.class);
    }
    public boolean add(ReceiptManagementEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReceiptManagementEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReceiptManagementEntryInfo item)
    {
        return removeObject(item);
    }
    public ReceiptManagementEntryInfo get(int index)
    {
        return(ReceiptManagementEntryInfo)getObject(index);
    }
    public ReceiptManagementEntryInfo get(Object key)
    {
        return(ReceiptManagementEntryInfo)getObject(key);
    }
    public void set(int index, ReceiptManagementEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReceiptManagementEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReceiptManagementEntryInfo item)
    {
        return super.indexOf(item);
    }
}