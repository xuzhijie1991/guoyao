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

public interface IRevVerifyRedEntry extends ICoreBillEntryBase
{
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RevVerifyRedEntryInfo getRevVerifyRedEntryInfo(String oql) throws BOSException, EASBizException;
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection() throws BOSException;
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection(EntityViewInfo view) throws BOSException;
    public RevVerifyRedEntryCollection getRevVerifyRedEntryCollection(String oql) throws BOSException;
}