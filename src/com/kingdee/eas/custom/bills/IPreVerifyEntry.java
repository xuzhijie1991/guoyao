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

public interface IPreVerifyEntry extends ICoreBillEntryBase
{
    public PreVerifyEntryInfo getPreVerifyEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public PreVerifyEntryInfo getPreVerifyEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public PreVerifyEntryInfo getPreVerifyEntryInfo(String oql) throws BOSException, EASBizException;
    public PreVerifyEntryCollection getPreVerifyEntryCollection() throws BOSException;
    public PreVerifyEntryCollection getPreVerifyEntryCollection(EntityViewInfo view) throws BOSException;
    public PreVerifyEntryCollection getPreVerifyEntryCollection(String oql) throws BOSException;
}