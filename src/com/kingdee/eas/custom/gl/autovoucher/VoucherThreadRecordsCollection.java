package com.kingdee.eas.custom.gl.autovoucher;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class VoucherThreadRecordsCollection extends AbstractObjectCollection 
{
    public VoucherThreadRecordsCollection()
    {
        super(VoucherThreadRecordsInfo.class);
    }
    public boolean add(VoucherThreadRecordsInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(VoucherThreadRecordsCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(VoucherThreadRecordsInfo item)
    {
        return removeObject(item);
    }
    public VoucherThreadRecordsInfo get(int index)
    {
        return(VoucherThreadRecordsInfo)getObject(index);
    }
    public VoucherThreadRecordsInfo get(Object key)
    {
        return(VoucherThreadRecordsInfo)getObject(key);
    }
    public void set(int index, VoucherThreadRecordsInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(VoucherThreadRecordsInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(VoucherThreadRecordsInfo item)
    {
        return super.indexOf(item);
    }
}