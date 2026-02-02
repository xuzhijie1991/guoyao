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
import com.kingdee.eas.custom.businessbills.ContractChangeCollection;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.businessbills.ContractChangeInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface ContractChangeController extends CoreBillBaseController
{
    public ContractChangeCollection getContractChangeCollection(Context ctx) throws BOSException, RemoteException;
    public ContractChangeCollection getContractChangeCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public ContractChangeCollection getContractChangeCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public ContractChangeInfo getContractChangeInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public ContractChangeInfo getContractChangeInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public ContractChangeInfo getContractChangeInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public void genByContractDiff(Context ctx, TenantContractInfo oldContract, TenantContractInfo newContract) throws BOSException, RemoteException;
}