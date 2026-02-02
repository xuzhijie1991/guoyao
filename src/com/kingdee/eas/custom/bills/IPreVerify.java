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

public interface IPreVerify extends ICoreBillBase
{
    public PreVerifyCollection getPreVerifyCollection() throws BOSException;
    public PreVerifyCollection getPreVerifyCollection(EntityViewInfo view) throws BOSException;
    public PreVerifyCollection getPreVerifyCollection(String oql) throws BOSException;
    public PreVerifyInfo getPreVerifyInfo(IObjectPK pk) throws BOSException, EASBizException;
    public PreVerifyInfo getPreVerifyInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public PreVerifyInfo getPreVerifyInfo(String oql) throws BOSException, EASBizException;
}