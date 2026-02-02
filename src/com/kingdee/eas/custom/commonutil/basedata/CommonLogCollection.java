package com.kingdee.eas.custom.commonutil.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class CommonLogCollection extends AbstractObjectCollection 
{
    public CommonLogCollection()
    {
        super(CommonLogInfo.class);
    }
    public boolean add(CommonLogInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(CommonLogCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(CommonLogInfo item)
    {
        return removeObject(item);
    }
    public CommonLogInfo get(int index)
    {
        return(CommonLogInfo)getObject(index);
    }
    public CommonLogInfo get(Object key)
    {
        return(CommonLogInfo)getObject(key);
    }
    public void set(int index, CommonLogInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(CommonLogInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(CommonLogInfo item)
    {
        return super.indexOf(item);
    }
}