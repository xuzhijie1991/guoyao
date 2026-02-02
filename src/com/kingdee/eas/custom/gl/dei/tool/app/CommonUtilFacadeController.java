package com.kingdee.eas.custom.gl.dei.tool.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CommonUtilFacadeController extends BizController
{
    public JSONObject getTemplateJson(Context ctx, String templateNum) throws BOSException, RemoteException;
    public void test(Context ctx, String param) throws BOSException, EASBizException, RemoteException;
    public String getAccessToken(Context ctx, boolean isCurrentUser) throws BOSException, RemoteException;
    public void callEleasingFun(Context ctx, ArrayList invoiceIDList) throws BOSException, EASBizException, RemoteException;
}