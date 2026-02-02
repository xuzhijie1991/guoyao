package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ReceiptPrintingBillCollection extends AbstractObjectCollection 
{
    public ReceiptPrintingBillCollection()
    {
        super(ReceiptPrintingBillInfo.class);
    }
    public boolean add(ReceiptPrintingBillInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ReceiptPrintingBillCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ReceiptPrintingBillInfo item)
    {
        return removeObject(item);
    }
    public ReceiptPrintingBillInfo get(int index)
    {
        return(ReceiptPrintingBillInfo)getObject(index);
    }
    public ReceiptPrintingBillInfo get(Object key)
    {
        return(ReceiptPrintingBillInfo)getObject(key);
    }
    public void set(int index, ReceiptPrintingBillInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ReceiptPrintingBillInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ReceiptPrintingBillInfo item)
    {
        return super.indexOf(item);
    }
}