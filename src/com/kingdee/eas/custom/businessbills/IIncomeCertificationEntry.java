package com.kingdee.eas.custom.businessbills;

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

public interface IIncomeCertificationEntry extends ICoreBillEntryBase
{
    public boolean exists(IObjectPK pk) throws BOSException, EASBizException;
    public boolean exists(FilterInfo filter) throws BOSException, EASBizException;
    public boolean exists(String oql) throws BOSException, EASBizException;
    public IncomeCertificationEntryInfo getIncomeCertificationEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public IncomeCertificationEntryInfo getIncomeCertificationEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public IncomeCertificationEntryInfo getIncomeCertificationEntryInfo(String oql) throws BOSException, EASBizException;
    public IObjectPK addnew(IncomeCertificationEntryInfo model) throws BOSException, EASBizException;
    public void addnew(IObjectPK pk, IncomeCertificationEntryInfo model) throws BOSException, EASBizException;
    public void update(IObjectPK pk, IncomeCertificationEntryInfo model) throws BOSException, EASBizException;
    public void updatePartial(IncomeCertificationEntryInfo model, SelectorItemCollection selector) throws BOSException, EASBizException;
    public void updateBigObject(IObjectPK pk, IncomeCertificationEntryInfo model) throws BOSException;
    public void delete(IObjectPK pk) throws BOSException, EASBizException;
    public IObjectPK[] getPKList() throws BOSException, EASBizException;
    public IObjectPK[] getPKList(String oql) throws BOSException, EASBizException;
    public IObjectPK[] getPKList(FilterInfo filter, SorterItemCollection sorter) throws BOSException, EASBizException;
    public IncomeCertificationEntryCollection getIncomeCertificationEntryCollection() throws BOSException;
    public IncomeCertificationEntryCollection getIncomeCertificationEntryCollection(EntityViewInfo view) throws BOSException;
    public IncomeCertificationEntryCollection getIncomeCertificationEntryCollection(String oql) throws BOSException;
    public IObjectPK[] delete(FilterInfo filter) throws BOSException, EASBizException;
    public IObjectPK[] delete(String oql) throws BOSException, EASBizException;
    public void delete(IObjectPK[] arrayPK) throws BOSException, EASBizException;
}