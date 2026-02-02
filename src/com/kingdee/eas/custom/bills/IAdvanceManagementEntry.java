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

public interface IAdvanceManagementEntry extends ICoreBillEntryBase
{
    public AdvanceManagementEntryInfo getAdvanceManagementEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public AdvanceManagementEntryInfo getAdvanceManagementEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public AdvanceManagementEntryInfo getAdvanceManagementEntryInfo(String oql) throws BOSException, EASBizException;
    public AdvanceManagementEntryCollection getAdvanceManagementEntryCollection() throws BOSException;
    public AdvanceManagementEntryCollection getAdvanceManagementEntryCollection(EntityViewInfo view) throws BOSException;
    public AdvanceManagementEntryCollection getAdvanceManagementEntryCollection(String oql) throws BOSException;
}