package com.kingdee.eas.custom.commonutil.facade.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.io.File;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CommonUtilFacadeController extends BizController
{
    public void checkMulCalls(Context ctx, int limit) throws BOSException, EASBizException, RemoteException;
    public void checkRomoteLocate(Context ctx) throws BOSException, EASBizException, RemoteException;
    public String getCurrentTimeStamp(Context ctx) throws BOSException, RemoteException;
    public void addLog(Context ctx, String interfaceType, String eleasingCode, String requestStr, String responseStr, boolean isSuccess, String remark) throws BOSException, RemoteException;
    public void sendMsg(Context ctx, String title, String body, String sender, String receiveID) throws BOSException, RemoteException;
    public String getCustomNum(Context ctx, IObjectValue model, int ws) throws BOSException, EASBizException, RemoteException;
    public String getTxtContents(Context ctx, String filePath) throws BOSException, EASBizException, RemoteException;
    public void downloadTxt(Context ctx, File file, String filepath) throws BOSException, EASBizException, RemoteException;
    public void callbackLogOfFail(Context ctx, String eleasingCode, String msg) throws BOSException, RemoteException;
    public JSONObject batchCall(Context ctx, String type, ArrayList logIds) throws BOSException, RemoteException;
}