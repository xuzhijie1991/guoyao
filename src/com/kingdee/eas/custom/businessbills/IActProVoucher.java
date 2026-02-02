package com.kingdee.eas.custom.businessbills;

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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IActProVoucher extends ICoreBillBase
{
    public ActProVoucherCollection getActProVoucherCollection() throws BOSException;
    public ActProVoucherCollection getActProVoucherCollection(EntityViewInfo view) throws BOSException;
    public ActProVoucherCollection getActProVoucherCollection(String oql) throws BOSException;
    public ActProVoucherInfo getActProVoucherInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ActProVoucherInfo getActProVoucherInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ActProVoucherInfo getActProVoucherInfo(String oql) throws BOSException, EASBizException;
}