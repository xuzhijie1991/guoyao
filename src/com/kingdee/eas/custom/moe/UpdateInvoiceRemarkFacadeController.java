package com.kingdee.eas.custom.moe;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface UpdateInvoiceRemarkFacadeController extends BizController
{
    public String UpdateInvoiceRemarkInRpt(Context ctx, Map pmss_updateInvoiceRemark, String psParam) throws BOSException, RemoteException;
}