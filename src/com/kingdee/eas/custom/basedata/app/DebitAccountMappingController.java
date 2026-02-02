package com.kingdee.eas.custom.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.basedata.DebitAccountMappingCollection;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.eas.custom.basedata.DebitAccountMappingInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DebitAccountMappingController extends DataBaseController
{
    public DebitAccountMappingInfo getDebitAccountMappingInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public DebitAccountMappingInfo getDebitAccountMappingInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public DebitAccountMappingInfo getDebitAccountMappingInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public DebitAccountMappingCollection getDebitAccountMappingCollection(Context ctx) throws BOSException, RemoteException;
    public DebitAccountMappingCollection getDebitAccountMappingCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public DebitAccountMappingCollection getDebitAccountMappingCollection(Context ctx, String oql) throws BOSException, RemoteException;
}