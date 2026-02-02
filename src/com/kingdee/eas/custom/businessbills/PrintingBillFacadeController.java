package com.kingdee.eas.custom.businessbills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.List;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface PrintingBillFacadeController extends BizController
{
    public void autoPrint(Context ctx) throws BOSException, RemoteException;
    public String[] printByIdList(Context ctx, List idList) throws BOSException, RemoteException;
    public String[] printByIdArray(Context ctx, String[] paRecPrtIdArray) throws BOSException, RemoteException;
    public String[] RecPrtNotifyPrinted(Context ctx, String[] pasRecPrtIds) throws BOSException, RemoteException;
}