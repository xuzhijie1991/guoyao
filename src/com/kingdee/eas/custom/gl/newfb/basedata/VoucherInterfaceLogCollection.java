package com.kingdee.eas.custom.gl.newfb.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class VoucherInterfaceLogCollection extends AbstractObjectCollection 
{
    public VoucherInterfaceLogCollection()
    {
        super(VoucherInterfaceLogInfo.class);
    }
    public boolean add(VoucherInterfaceLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(VoucherInterfaceLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(VoucherInterfaceLogInfo item)
    {
        return removeObject(item);
    }
    public VoucherInterfaceLogInfo get(int index)
    {
        return(VoucherInterfaceLogInfo)getObject(index);
    }
    public VoucherInterfaceLogInfo get(Object key)
    {
        return(VoucherInterfaceLogInfo)getObject(key);
    }
    public void set(int index, VoucherInterfaceLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(VoucherInterfaceLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(VoucherInterfaceLogInfo item)
    {
        return super.indexOf(item);
    }
}