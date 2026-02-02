package com.kingdee.eas.custom.gl.bizupdate.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface BizUpdateFacadeController extends BizController
{
    public void clearBigLog4Invoice(Context ctx) throws BOSException, RemoteException;
    public String callbackBiz(Context ctx, String bizSysNo, JSONObject jsonObj) throws BOSException, EASBizException, RemoteException;
    public String stressTestOfInvoice(Context ctx, int times, boolean isSDP) throws BOSException, RemoteException;
    public void newInvocieReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException, RemoteException;
    public void newPrintReturn(Context ctx, int preDayNumber) throws BOSException, EASBizException, RemoteException;
    public void dealWork(Context ctx, String bizSysNo) throws BOSException, EASBizException, RemoteException;
    public void runData(Context ctx, String bizSysNo) throws BOSException, EASBizException, RemoteException;
}