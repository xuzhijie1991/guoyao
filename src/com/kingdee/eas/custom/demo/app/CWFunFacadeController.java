package com.kingdee.eas.custom.demo.app;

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
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CWFunFacadeController extends BizController
{
    public String fun1(Context ctx, String sourceSys, String params) throws BOSException, EASBizException, RemoteException;
    public String fun2(Context ctx, String sourceSys, String params) throws BOSException, EASBizException, RemoteException;
}