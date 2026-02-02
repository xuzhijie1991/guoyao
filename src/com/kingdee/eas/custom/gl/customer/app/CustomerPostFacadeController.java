package com.kingdee.eas.custom.gl.customer.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CustomerPostFacadeController extends BizController
{
    public String customerChange(Context ctx, String csm) throws BOSException, EASBizException, RemoteException;
    public void customerChangeEas(Context ctx, String billNumber, String csm) throws BOSException, EASBizException, RemoteException;
    public void addLog(Context ctx, String name, String requestMsg, String responseMsg, boolean isSucceed) throws BOSException, RemoteException;
    public void manual(Context ctx, IObjectValue billi) throws BOSException, EASBizException, RemoteException;
}