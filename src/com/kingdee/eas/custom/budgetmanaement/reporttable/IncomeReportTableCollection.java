package com.kingdee.eas.custom.budgetmanaement.reporttable;

import com.kingdee.bos.dao.AbstractObjectCollection;
import com.kingdee.bos.dao.IObjectPK;

public class IncomeReportTableCollection extends AbstractObjectCollection 
{
    public IncomeReportTableCollection()
    {
        super(IncomeReportTableInfo.class);
    }
    public boolean add(IncomeReportTableInfo item)
    {
        return addObject(item);
    }
    public boolean addCollection(IncomeReportTableCollection item)
    {
        return addObjectCollection(item);
    }
    public boolean remove(IncomeReportTableInfo item)
    {
        return removeObject(item);
    }
    public IncomeReportTableInfo get(int index)
    {
        return(IncomeReportTableInfo)getObject(index);
    }
    public IncomeReportTableInfo get(Object key)
    {
        return(IncomeReportTableInfo)getObject(key);
    }
    public void set(int index, IncomeReportTableInfo item)
    {
        setObject(index, item);
    }
    public boolean contains(IncomeReportTableInfo item)
    {
        return containsObject(item);
    }
    public boolean contains(Object key)
    {
        return containsKey(key);
    }
    public int indexOf(IncomeReportTableInfo item)
    {
        return super.indexOf(item);
    }
}