package com.kingdee.eas.custom.gl.newfb.basedata;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IVoucherInterfaceLog extends IDataBase
{
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public VoucherInterfaceLogInfo getVoucherInterfaceLogInfo(String oql) throws BOSException, EASBizException;
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection() throws BOSException;
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection(EntityViewInfo view) throws BOSException;
    public VoucherInterfaceLogCollection getVoucherInterfaceLogCollection(String oql) throws BOSException;
}