package com.kingdee.eas.custom.businessbills.app;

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
import com.kingdee.eas.custom.businessbills.IncomeCertificationCollection;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.custom.businessbills.IncomeCertificationInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface IncomeCertificationController extends DataBaseController
{
    public IncomeCertificationInfo getIncomeCertificationInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public IncomeCertificationInfo getIncomeCertificationInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public IncomeCertificationInfo getIncomeCertificationInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public IncomeCertificationCollection getIncomeCertificationCollection(Context ctx) throws BOSException, RemoteException;
    public IncomeCertificationCollection getIncomeCertificationCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public IncomeCertificationCollection getIncomeCertificationCollection(Context ctx, String oql) throws BOSException, RemoteException;
}