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

public interface IRevVerifyEntry extends ICoreBillEntryBase
{
    public RevVerifyEntryInfo getRevVerifyEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RevVerifyEntryInfo getRevVerifyEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RevVerifyEntryInfo getRevVerifyEntryInfo(String oql) throws BOSException, EASBizException;
    public RevVerifyEntryCollection getRevVerifyEntryCollection() throws BOSException;
    public RevVerifyEntryCollection getRevVerifyEntryCollection(EntityViewInfo view) throws BOSException;
    public RevVerifyEntryCollection getRevVerifyEntryCollection(String oql) throws BOSException;
}