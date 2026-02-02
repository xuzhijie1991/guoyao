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

public interface IMarginDeduction extends ICoreBillBase
{
    public MarginDeductionCollection getMarginDeductionCollection() throws BOSException;
    public MarginDeductionCollection getMarginDeductionCollection(EntityViewInfo view) throws BOSException;
    public MarginDeductionCollection getMarginDeductionCollection(String oql) throws BOSException;
    public MarginDeductionInfo getMarginDeductionInfo(IObjectPK pk) throws BOSException, EASBizException;
    public MarginDeductionInfo getMarginDeductionInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public MarginDeductionInfo getMarginDeductionInfo(String oql) throws BOSException, EASBizException;
}