package com.kingdee.eas.custom.businessbills.lpr.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRCollection;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.custom.businessbills.lpr.DetialLPRInfo;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DetialLPRController extends CoreBillBaseController
{
    public DetialLPRCollection getDetialLPRCollection(Context ctx) throws BOSException, RemoteException;
    public DetialLPRCollection getDetialLPRCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public DetialLPRCollection getDetialLPRCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public DetialLPRInfo getDetialLPRInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public DetialLPRInfo getDetialLPRInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public DetialLPRInfo getDetialLPRInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
}