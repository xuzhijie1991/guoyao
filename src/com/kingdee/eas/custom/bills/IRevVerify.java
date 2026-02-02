package com.kingdee.eas.custom.bills;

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

public interface IRevVerify extends ICoreBillBase
{
    public RevVerifyCollection getRevVerifyCollection() throws BOSException;
    public RevVerifyCollection getRevVerifyCollection(EntityViewInfo view) throws BOSException;
    public RevVerifyCollection getRevVerifyCollection(String oql) throws BOSException;
    public RevVerifyInfo getRevVerifyInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RevVerifyInfo getRevVerifyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RevVerifyInfo getRevVerifyInfo(String oql) throws BOSException, EASBizException;
}