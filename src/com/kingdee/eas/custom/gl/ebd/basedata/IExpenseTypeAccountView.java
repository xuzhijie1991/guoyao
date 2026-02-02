package com.kingdee.eas.custom.gl.ebd.basedata;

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
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IExpenseTypeAccountView extends IDataBase
{
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ExpenseTypeAccountViewInfo getExpenseTypeAccountViewInfo(String oql) throws BOSException, EASBizException;
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection() throws BOSException;
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection(EntityViewInfo view) throws BOSException;
    public ExpenseTypeAccountViewCollection getExpenseTypeAccountViewCollection(String oql) throws BOSException;
}