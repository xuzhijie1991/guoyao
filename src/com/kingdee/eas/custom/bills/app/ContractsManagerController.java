package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.bills.ContractsManagerInfo;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.bills.ContractsManagerCollection;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface ContractsManagerController extends CoreBillBaseController
{
    public ContractsManagerCollection getContractsManagerCollection(Context ctx) throws BOSException, RemoteException;
    public ContractsManagerCollection getContractsManagerCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public ContractsManagerCollection getContractsManagerCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public ContractsManagerInfo getContractsManagerInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public ContractsManagerInfo getContractsManagerInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public ContractsManagerInfo getContractsManagerInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
}