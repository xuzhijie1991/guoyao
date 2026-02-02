package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.bills.DistributionTaxInInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.bills.DistributionTaxInCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DistributionTaxInController extends CoreBillBaseController
{
    public DistributionTaxInCollection getDistributionTaxInCollection(Context ctx) throws BOSException, RemoteException;
    public DistributionTaxInCollection getDistributionTaxInCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public DistributionTaxInCollection getDistributionTaxInCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public DistributionTaxInInfo getDistributionTaxInInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public DistributionTaxInInfo getDistributionTaxInInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public DistributionTaxInInfo getDistributionTaxInInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
}