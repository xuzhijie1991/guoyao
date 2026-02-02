package com.kingdee.eas.custom.gl.cf.basedata;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class ActProTemplateMappingCompanyEntryCollection extends AbstractObjectCollection 
{
    public ActProTemplateMappingCompanyEntryCollection()
    {
        super(ActProTemplateMappingCompanyEntryInfo.class);
    }
    public boolean add(ActProTemplateMappingCompanyEntryInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(ActProTemplateMappingCompanyEntryCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(ActProTemplateMappingCompanyEntryInfo item)
    {
        return removeObject(item);
    }
    public ActProTemplateMappingCompanyEntryInfo get(int index)
    {
        return(ActProTemplateMappingCompanyEntryInfo)getObject(index);
    }
    public ActProTemplateMappingCompanyEntryInfo get(Object key)
    {
        return(ActProTemplateMappingCompanyEntryInfo)getObject(key);
    }
    public void set(int index, ActProTemplateMappingCompanyEntryInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(ActProTemplateMappingCompanyEntryInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(ActProTemplateMappingCompanyEntryInfo item)
    {
        return super.indexOf(item);
    }
}