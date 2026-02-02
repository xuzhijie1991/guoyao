package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class SingleBankApplyCollection extends AbstractObjectCollection 
{
    public SingleBankApplyCollection()
    {
        super(SingleBankApplyInfo.class);
    }
    public boolean add(SingleBankApplyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(SingleBankApplyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(SingleBankApplyInfo item)
    {
        return removeObject(item);
    }
    public SingleBankApplyInfo get(int index)
    {
        return(SingleBankApplyInfo)getObject(index);
    }
    public SingleBankApplyInfo get(Object key)
    {
        return(SingleBankApplyInfo)getObject(key);
    }
    public void set(int index, SingleBankApplyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(SingleBankApplyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(SingleBankApplyInfo item)
    {
        return super.indexOf(item);
    }
}