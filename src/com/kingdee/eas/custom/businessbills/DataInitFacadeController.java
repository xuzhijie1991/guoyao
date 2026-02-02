package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface DataInitFacadeController extends BizController
{
    public void contractInit(Context ctx) throws BOSException, RemoteException;
    public void contractRentInit(Context ctx) throws BOSException, RemoteException;
    public void actRevInit(Context ctx) throws BOSException, RemoteException;
    public void revBillInit(Context ctx) throws BOSException, RemoteException;
}