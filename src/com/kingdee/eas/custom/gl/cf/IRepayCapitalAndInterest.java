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

public interface IRepayCapitalAndInterest extends ICoreBillBase
{
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection() throws BOSException;
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection(EntityViewInfo view) throws BOSException;
    public RepayCapitalAndInterestCollection getRepayCapitalAndInterestCollection(String oql) throws BOSException;
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RepayCapitalAndInterestInfo getRepayCapitalAndInterestInfo(String oql) throws BOSException, EASBizException;
}