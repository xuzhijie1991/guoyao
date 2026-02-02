package com.kingdee.eas.custom.budgetmanaement.reportlog;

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

public interface IBudgetRunLog extends ICoreBillBase
{
    public BudgetRunLogCollection getBudgetRunLogCollection() throws BOSException;
    public BudgetRunLogCollection getBudgetRunLogCollection(EntityViewInfo view) throws BOSException;
    public BudgetRunLogCollection getBudgetRunLogCollection(String oql) throws BOSException;
    public BudgetRunLogInfo getBudgetRunLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BudgetRunLogInfo getBudgetRunLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BudgetRunLogInfo getBudgetRunLogInfo(String oql) throws BOSException, EASBizException;
}