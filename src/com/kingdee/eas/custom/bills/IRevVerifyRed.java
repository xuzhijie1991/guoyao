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

public interface IRevVerifyRed extends ICoreBillBase
{
    public RevVerifyRedCollection getRevVerifyRedCollection() throws BOSException;
    public RevVerifyRedCollection getRevVerifyRedCollection(EntityViewInfo view) throws BOSException;
    public RevVerifyRedCollection getRevVerifyRedCollection(String oql) throws BOSException;
    public RevVerifyRedInfo getRevVerifyRedInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RevVerifyRedInfo getRevVerifyRedInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RevVerifyRedInfo getRevVerifyRedInfo(String oql) throws BOSException, EASBizException;
}