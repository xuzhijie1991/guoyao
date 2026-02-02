package com.kingdee.eas.custom.businessbills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.eas.custom.businessbills.TenantContractInfo;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.custom.businessbills.ContractChangeTypeEnum;
import com.kingdee.eas.custom.businessbills.TenantContractCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface TenantContractController extends CoreBillBaseController
{
    public TenantContractCollection getTenantContractCollection(Context ctx) throws BOSException, RemoteException;
    public TenantContractCollection getTenantContractCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public TenantContractCollection getTenantContractCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public TenantContractInfo getTenantContractInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public TenantContractInfo getTenantContractInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public TenantContractInfo getTenantContractInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public IObjectPK sysContract(Context ctx, TenantContractInfo info, String logId) throws BOSException, EASBizException, RemoteException;
    public IObjectPK start(Context ctx, TenantContractInfo info, String logId) throws BOSException, EASBizException, RemoteException;
    public IObjectPK change(Context ctx, TenantContractInfo info, ContractChangeTypeEnum changeType, String logId) throws BOSException, EASBizException, RemoteException;
    public void interestChange(Context ctx, TenantContractInfo info, String logId) throws BOSException, EASBizException, RemoteException;
}