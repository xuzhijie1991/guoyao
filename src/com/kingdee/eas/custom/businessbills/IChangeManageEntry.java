package com.kingdee.eas.custom.businessbills;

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

public interface IChangeManageEntry extends ICoreBillEntryBase
{
    public ChangeManageEntryInfo getChangeManageEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ChangeManageEntryInfo getChangeManageEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ChangeManageEntryInfo getChangeManageEntryInfo(String oql) throws BOSException, EASBizException;
    public ChangeManageEntryCollection getChangeManageEntryCollection() throws BOSException;
    public ChangeManageEntryCollection getChangeManageEntryCollection(EntityViewInfo view) throws BOSException;
    public ChangeManageEntryCollection getChangeManageEntryCollection(String oql) throws BOSException;
}