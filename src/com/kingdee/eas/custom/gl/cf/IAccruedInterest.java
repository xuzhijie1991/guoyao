package com.kingdee.eas.custom.gl.cf;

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

public interface IAccruedInterest extends ICoreBillBase
{
    public AccruedInterestCollection getAccruedInterestCollection() throws BOSException;
    public AccruedInterestCollection getAccruedInterestCollection(EntityViewInfo view) throws BOSException;
    public AccruedInterestCollection getAccruedInterestCollection(String oql) throws BOSException;
    public AccruedInterestInfo getAccruedInterestInfo(IObjectPK pk) throws BOSException, EASBizException;
    public AccruedInterestInfo getAccruedInterestInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public AccruedInterestInfo getAccruedInterestInfo(String oql) throws BOSException, EASBizException;
}