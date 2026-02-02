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

public interface IConfirmIncome extends ICoreBillBase
{
    public ConfirmIncomeCollection getConfirmIncomeCollection() throws BOSException;
    public ConfirmIncomeCollection getConfirmIncomeCollection(EntityViewInfo view) throws BOSException;
    public ConfirmIncomeCollection getConfirmIncomeCollection(String oql) throws BOSException;
    public ConfirmIncomeInfo getConfirmIncomeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ConfirmIncomeInfo getConfirmIncomeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ConfirmIncomeInfo getConfirmIncomeInfo(String oql) throws BOSException, EASBizException;
}