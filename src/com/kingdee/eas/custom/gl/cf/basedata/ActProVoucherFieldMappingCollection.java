package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ActProVoucherFieldMappingCollection extends AbstractObjectCollection 
{
    public ActProVoucherFieldMappingCollection()
    {
        super(ActProVoucherFieldMappingInfo.class);
    }
    public boolean add(ActProVoucherFieldMappingInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ActProVoucherFieldMappingCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ActProVoucherFieldMappingInfo item)
    {
        return removeObject(item);
    }
    public ActProVoucherFieldMappingInfo get(int index)
    {
        return(ActProVoucherFieldMappingInfo)getObject(index);
    }
    public ActProVoucherFieldMappingInfo get(Object key)
    {
        return(ActProVoucherFieldMappingInfo)getObject(key);
    }
    public void set(int index, ActProVoucherFieldMappingInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ActProVoucherFieldMappingInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ActProVoucherFieldMappingInfo item)
    {
        return super.indexOf(item);
    }
}