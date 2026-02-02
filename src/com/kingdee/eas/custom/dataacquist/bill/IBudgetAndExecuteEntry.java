package com.kingdee.eas.custom.dataacquist.bill;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.eas.framework.ICoreBillEntryBase;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.dao.IObjectPK;
import com.kingdee.bos.metadata.entity.EntityViewInfo;
import java.lang.String;
import com.kingdee.eas.framework.CoreBaseInfo;
import com.kingdee.eas.framework.CoreBaseCollection;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IBudgetAndExecuteEntry extends ICoreBillEntryBase
{
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BudgetAndExecuteEntryInfo getBudgetAndExecuteEntryInfo(String oql) throws BOSException, EASBizException;
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection() throws BOSException;
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection(EntityViewInfo view) throws BOSException;
    public BudgetAndExecuteEntryCollection getBudgetAndExecuteEntryCollection(String oql) throws BOSException;
}