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

public interface IIncomeSummary extends ICoreBillBase
{
    public IncomeSummaryCollection getIncomeSummaryCollection() throws BOSException;
    public IncomeSummaryCollection getIncomeSummaryCollection(EntityViewInfo view) throws BOSException;
    public IncomeSummaryCollection getIncomeSummaryCollection(String oql) throws BOSException;
    public IncomeSummaryInfo getIncomeSummaryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public IncomeSummaryInfo getIncomeSummaryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public IncomeSummaryInfo getIncomeSummaryInfo(String oql) throws BOSException, EASBizException;
}