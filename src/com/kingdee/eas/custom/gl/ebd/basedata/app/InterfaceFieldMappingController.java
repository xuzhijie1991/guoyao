package com.kingdee.eas.custom.gl.ebd.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.eas.custom.gl.ebd.basedata.InterfaceFieldMappingInfo;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.eas.custom.gl.ebd.basedata.InterfaceFieldMappingCollection;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface InterfaceFieldMappingController extends DataBaseController
{
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public InterfaceFieldMappingInfo getInterfaceFieldMappingInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection(Context ctx) throws BOSException, RemoteException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public InterfaceFieldMappingCollection getInterfaceFieldMappingCollection(Context ctx, String oql) throws BOSException, RemoteException;
}