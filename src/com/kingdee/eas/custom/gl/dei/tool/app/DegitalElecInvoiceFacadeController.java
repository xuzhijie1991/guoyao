package com.kingdee.eas.custom.gl.dei.tool.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DegitalElecInvoiceFacadeController extends BizController
{
    public JSONObject invoiceApply2XH(Context ctx, String bizID, String json) throws BOSException, RemoteException;
    public JSONObject invoiceApply2XHBatch(Context ctx, String bizID, String json) throws BOSException, RemoteException;
    public JSONObject invoiceApply2XHFront(Context ctx, Set billIdSet) throws BOSException, RemoteException;
    public JSONObject redConfirm2XH(Context ctx, String bizID, String json) throws BOSException, RemoteException;
    public JSONObject redConfirm2XHFront(Context ctx, Set billIdSet) throws BOSException, RemoteException;
    public JSONObject redConfirm2XHBatch(Context ctx, String bizID, String jsonArr) throws BOSException, RemoteException;
    public JSONObject invoiceApply2XHWithDraw(Context ctx, String bizID, String json) throws BOSException, RemoteException;
    public JSONObject invoiceApply2XHWithDrawBatch(Context ctx, String bizID, String json) throws BOSException, RemoteException;
    public JSONObject invoiceApply2XHWithDrawFront(Context ctx, Set billSet) throws BOSException, RemoteException;
    public void redConfirm2XHRevoke(Context ctx, JSONObject jsonObj) throws BOSException, RemoteException;
    public Map redConfirm2XHRevokeFront(Context ctx, Set billIdSet) throws BOSException, RemoteException;
    public void botpMakeInvoiceOfXH(Context ctx, String params) throws BOSException, RemoteException;
    public String callXH(Context ctx, String type, String params) throws BOSException, RemoteException;
}