package com.kingdee.eas.custom.bizinterface.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogInfo;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.custom.bizinterface.InvoiceIntefaceLogCollection;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface InvoiceIntefaceLogController extends DataBaseController
{
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public InvoiceIntefaceLogInfo getInvoiceIntefaceLogInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(Context ctx) throws BOSException, RemoteException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public InvoiceIntefaceLogCollection getInvoiceIntefaceLogCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public String readDateFromFileByJsonCashUtil(Context ctx, String dyncFolder, String dyncFileName, String characterCode) throws BOSException, EASBizException, RemoteException;
    public void callEleasingInterfaceRes(Context ctx, String requestDateJsonStr) throws BOSException, EASBizException, RemoteException;
}