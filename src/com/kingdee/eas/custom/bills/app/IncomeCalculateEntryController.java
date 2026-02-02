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
import com.kingdee.eas.custom.bills.IncomeCalculateEntryInfo;
import com.kingdee.eas.framework.app.CoreBillEntryBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.bills.IncomeCalculateEntryCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface IncomeCalculateEntryController extends CoreBillEntryBaseController
{
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(Context ctx) throws BOSException, RemoteException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(Context ctx, String oql) throws BOSException, RemoteException;
}