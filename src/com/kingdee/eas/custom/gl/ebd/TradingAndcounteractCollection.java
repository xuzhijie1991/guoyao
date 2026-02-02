package com.kingdee.eas.custom.gl.ebd;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class TradingAndcounteractCollection extends AbstractObjectCollection 
{
    public TradingAndcounteractCollection()
    {
        super(TradingAndcounteractInfo.class);
    }
    public boolean add(TradingAndcounteractInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(TradingAndcounteractCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(TradingAndcounteractInfo item)
    {
        return removeObject(item);
    }
    public TradingAndcounteractInfo get(int index)
    {
        return(TradingAndcounteractInfo)getObject(index);
    }
    public TradingAndcounteractInfo get(Object key)
    {
        return(TradingAndcounteractInfo)getObject(key);
    }
    public void set(int index, TradingAndcounteractInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(TradingAndcounteractInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(TradingAndcounteractInfo item)
    {
        return super.indexOf(item);
    }
}