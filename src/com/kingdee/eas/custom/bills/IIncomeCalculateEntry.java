package com.kingdee.eas.custom.bills;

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

public interface IIncomeCalculateEntry extends ICoreBillEntryBase
{
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public IncomeCalculateEntryInfo getIncomeCalculateEntryInfo(String oql) throws BOSException, EASBizException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection() throws BOSException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(EntityViewInfo view) throws BOSException;
    public IncomeCalculateEntryCollection getIncomeCalculateEntryCollection(String oql) throws BOSException;
}