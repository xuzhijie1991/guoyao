package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.metadata.entity.SorterItemCollection;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.FilterInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

public interface IContractsManagerRevCalEntry extends ICoreBillEntryBase
{
    public boolean exists(IObjectPK pk) throws BOSException, EASBizException;
    public boolean exists(FilterInfo filter) throws BOSException, EASBizException;
    public boolean exists(String oql) throws BOSException, EASBizException;
    public ContractsManagerRevCalEntryInfo getContractsManagerRevCalEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ContractsManagerRevCalEntryInfo getContractsManagerRevCalEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ContractsManagerRevCalEntryInfo getContractsManagerRevCalEntryInfo(String oql) throws BOSException, EASBizException;
    public IObjectPK addnew(ContractsManagerRevCalEntryInfo model) throws BOSException, EASBizException;
    public void addnew(IObjectPK pk, ContractsManagerRevCalEntryInfo model) throws BOSException, EASBizException;
    public void update(IObjectPK pk, ContractsManagerRevCalEntryInfo model) throws BOSException, EASBizException;
    public void updatePartial(ContractsManagerRevCalEntryInfo model, SelectorItemCollection selector) throws BOSException, EASBizException;
    public void updateBigObject(IObjectPK pk, ContractsManagerRevCalEntryInfo model) throws BOSException;
    public void delete(IObjectPK pk) throws BOSException, EASBizException;
    public IObjectPK[] getPKList() throws BOSException, EASBizException;
    public IObjectPK[] getPKList(String oql) throws BOSException, EASBizException;
    public IObjectPK[] getPKList(FilterInfo filter, SorterItemCollection sorter) throws BOSException, EASBizException;
    public ContractsManagerRevCalEntryCollection getContractsManagerRevCalEntryCollection() throws BOSException;
    public ContractsManagerRevCalEntryCollection getContractsManagerRevCalEntryCollection(EntityViewInfo view) throws BOSException;
    public ContractsManagerRevCalEntryCollection getContractsManagerRevCalEntryCollection(String oql) throws BOSException;
    public IObjectPK[] delete(FilterInfo filter) throws BOSException, EASBizException;
    public IObjectPK[] delete(String oql) throws BOSException, EASBizException;
    public void delete(IObjectPK[] arrayPK) throws BOSException, EASBizException;
}