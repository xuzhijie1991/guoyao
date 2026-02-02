package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ActProTemplateMappingCompanyCollection extends AbstractObjectCollection 
{
    public ActProTemplateMappingCompanyCollection()
    {
        super(ActProTemplateMappingCompanyInfo.class);
    }
    public boolean add(ActProTemplateMappingCompanyInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ActProTemplateMappingCompanyCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ActProTemplateMappingCompanyInfo item)
    {
        return removeObject(item);
    }
    public ActProTemplateMappingCompanyInfo get(int index)
    {
        return(ActProTemplateMappingCompanyInfo)getObject(index);
    }
    public ActProTemplateMappingCompanyInfo get(Object key)
    {
        return(ActProTemplateMappingCompanyInfo)getObject(key);
    }
    public void set(int index, ActProTemplateMappingCompanyInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ActProTemplateMappingCompanyInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ActProTemplateMappingCompanyInfo item)
    {
        return super.indexOf(item);
    }
}