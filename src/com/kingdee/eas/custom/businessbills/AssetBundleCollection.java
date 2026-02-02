package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class AssetBundleCollection extends AbstractObjectCollection 
{
    public AssetBundleCollection()
    {
        super(AssetBundleInfo.class);
    }
    public boolean add(AssetBundleInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(AssetBundleCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(AssetBundleInfo item)
    {
        return removeObject(item);
    }
    public AssetBundleInfo get(int index)
    {
        return(AssetBundleInfo)getObject(index);
    }
    public AssetBundleInfo get(Object key)
    {
        return(AssetBundleInfo)getObject(key);
    }
    public void set(int index, AssetBundleInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(AssetBundleInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(AssetBundleInfo item)
    {
        return super.indexOf(item);
    }
}