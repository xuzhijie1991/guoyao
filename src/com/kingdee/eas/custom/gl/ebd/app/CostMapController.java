package com.kingdee.eas.custom.gl.ebd.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.eas.custom.gl.ebd.CostMapCollection;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.custom.gl.ebd.CostMapInfo;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.app.CoreBillBaseController;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface CostMapController extends CoreBillBaseController
{
    public CostMapCollection getCostMapCollection(Context ctx) throws BOSException, RemoteException;
    public CostMapCollection getCostMapCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public CostMapCollection getCostMapCollection(Context ctx, String oql) throws BOSException, RemoteException;
    public CostMapInfo getCostMapInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public CostMapInfo getCostMapInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public CostMapInfo getCostMapInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
}