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

public interface IPreVerifyRed extends ICoreBillBase
{
    public PreVerifyRedCollection getPreVerifyRedCollection() throws BOSException;
    public PreVerifyRedCollection getPreVerifyRedCollection(EntityViewInfo view) throws BOSException;
    public PreVerifyRedCollection getPreVerifyRedCollection(String oql) throws BOSException;
    public PreVerifyRedInfo getPreVerifyRedInfo(IObjectPK pk) throws BOSException, EASBizException;
    public PreVerifyRedInfo getPreVerifyRedInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public PreVerifyRedInfo getPreVerifyRedInfo(String oql) throws BOSException, EASBizException;
}