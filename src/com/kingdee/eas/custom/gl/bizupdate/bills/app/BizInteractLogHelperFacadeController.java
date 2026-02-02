package com.kingdee.eas.custom.gl.bizupdate.bills.app;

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

public interface BizInteractLogHelperFacadeController extends BizController
{
    public void deal(Context ctx, String bizSysNo, String bizMethodNo, String tranNo, String data, int state) throws BOSException, EASBizException, RemoteException;
}