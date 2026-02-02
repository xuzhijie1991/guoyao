package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.eas.custom.bills.IncomeConfirmEntryCollection;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.CoreBillEntryBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.bills.IncomeConfirmEntryInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface IncomeConfirmEntryController extends CoreBillEntryBaseController
{
    public IncomeConfirmEntryInfo getIncomeConfirmEntryInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public IncomeConfirmEntryInfo getIncomeConfirmEntryInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public IncomeConfirmEntryInfo getIncomeConfirmEntryInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public IncomeConfirmEntryCollection getIncomeConfirmEntryCollection(Context ctx) throws BOSException, RemoteException;
    public IncomeConfirmEntryCollection getIncomeConfirmEntryCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public IncomeConfirmEntryCollection getIncomeConfirmEntryCollection(Context ctx, String oql) throws BOSException, RemoteException;
}