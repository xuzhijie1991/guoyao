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

public interface IConfirmIncomeEntry extends ICoreBillEntryBase
{
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ConfirmIncomeEntryInfo getConfirmIncomeEntryInfo(String oql) throws BOSException, EASBizException;
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection() throws BOSException;
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection(EntityViewInfo view) throws BOSException;
    public ConfirmIncomeEntryCollection getConfirmIncomeEntryCollection(String oql) throws BOSException;
}