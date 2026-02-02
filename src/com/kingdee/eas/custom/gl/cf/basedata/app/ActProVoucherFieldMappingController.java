package com.kingdee.eas.custom.gl.cf.basedata.app;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingInfo;
import com.kingdee.bos.Context;
import com.kingdee.eas.framework.app.DataBaseController;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import com.kingdee.eas.custom.gl.cf.basedata.ActProVoucherFieldMappingCollection;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;

import java.rmi.RemoteException;
import com.kingdee.bos.framework.ejb.BizController;

public interface ActProVoucherFieldMappingController extends DataBaseController
{
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(Context ctx, IObjectPK pk) throws BOSException, EASBizException, RemoteException;
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(Context ctx, IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException, RemoteException;
    public ActProVoucherFieldMappingInfo getActProVoucherFieldMappingInfo(Context ctx, String oql) throws BOSException, EASBizException, RemoteException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(Context ctx) throws BOSException, RemoteException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(Context ctx, EntityViewInfo view) throws BOSException, RemoteException;
    public ActProVoucherFieldMappingCollection getActProVoucherFieldMappingCollection(Context ctx, String oql) throws BOSException, RemoteException;
}