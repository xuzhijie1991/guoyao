package com.kingdee.eas.custom.gl.autovoucher.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface AutoSubmitVoucherFacadeController extends BizController
{
    public void autoSubmitVoucher(Context ctx) throws BOSException, EASBizException, RemoteException;
    public void threadExec(Context ctx, Set configIds) throws BOSException, EASBizException, RemoteException;
    public void threadForbid(Context ctx, String threadNum) throws BOSException, EASBizException, RemoteException;
    public void setSort(Context ctx, String IDs) throws BOSException, EASBizException, RemoteException;
}