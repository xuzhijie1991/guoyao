package com.kingdee.eas.custom.gl.cf;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TeamBankApplyCollection extends AbstractObjectCollection 
{
    public TeamBankApplyCollection()
    {
        super(TeamBankApplyInfo.class);
    }
    public boolean add(TeamBankApplyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TeamBankApplyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TeamBankApplyInfo item)
    {
        return removeObject(item);
    }
    public TeamBankApplyInfo get(int index)
    {
        return(TeamBankApplyInfo)getObject(index);
    }
    public TeamBankApplyInfo get(Object key)
    {
        return(TeamBankApplyInfo)getObject(key);
    }
    public void set(int index, TeamBankApplyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TeamBankApplyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TeamBankApplyInfo item)
    {
        return super.indexOf(item);
    }
}