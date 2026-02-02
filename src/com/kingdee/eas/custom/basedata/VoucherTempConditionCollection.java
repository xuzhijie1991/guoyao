package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class VoucherTempConditionCollection extends AbstractObjectCollection 
{
    public VoucherTempConditionCollection()
    {
        super(VoucherTempConditionInfo.class);
    }
    public boolean add(VoucherTempConditionInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(VoucherTempConditionCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(VoucherTempConditionInfo item)
    {
        return removeObject(item);
    }
    public VoucherTempConditionInfo get(int index)
    {
        return(VoucherTempConditionInfo)getObject(index);
    }
    public VoucherTempConditionInfo get(Object key)
    {
        return(VoucherTempConditionInfo)getObject(key);
    }
    public void set(int index, VoucherTempConditionInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(VoucherTempConditionInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(VoucherTempConditionInfo item)
    {
        return super.indexOf(item);
    }
}