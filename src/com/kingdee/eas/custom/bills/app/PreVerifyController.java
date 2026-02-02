package com.kingdee.eas.custom.bills.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.eas.custom.bills.PreVerifyCollection;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.eas.custom.bills.PreVerifyInfo;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface PreVerifyController extends CoreBillBaseController
{
    public PreVerifyCollection getPreVerifyCollection(Context ctx) throws BOSException, RemoteException;
    public PreVerifyCollection getPreVerifyCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public PreVerifyCollection getPreVerifyCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public PreVerifyInfo getPreVerifyInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public PreVerifyInfo getPreVerifyInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public PreVerifyInfo getPreVerifyInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
}