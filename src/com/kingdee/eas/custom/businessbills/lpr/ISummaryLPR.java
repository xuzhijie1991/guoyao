package com.kingdee.eas.custom.businessbills.lpr;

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

public interface ISummaryLPR extends ICoreBillBase
{
    public SummaryLPRCollection getSummaryLPRCollection() throws BOSException;
    public SummaryLPRCollection getSummaryLPRCollection(EntityViewInfo view) throws BOSException;
    public SummaryLPRCollection getSummaryLPRCollection(String oql) throws BOSException;
    public SummaryLPRInfo getSummaryLPRInfo(IObjectPK pk) throws BOSException, EASBizException;
    public SummaryLPRInfo getSummaryLPRInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public SummaryLPRInfo getSummaryLPRInfo(String oql) throws BOSException, EASBizException;
}