package com.kingdee.eas.custom.simplytools.vouchercheck.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import java.sql.Connection;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface VoucherCheckFacadeController extends BizController
{
    public String voucherCheck(Context ctx, String jsonStr) throws BOSException, RemoteException;
    public String checkHead(Context ctx, Connection srcConnection, Connection destConnection, String jsonStr) throws BOSException, RemoteException;
    public String formatResponse(Context ctx, String msg, boolean isSuccess) throws BOSException, RemoteException;
}