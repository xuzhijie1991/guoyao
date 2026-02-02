package com.kingdee.eas.custom.businessbills;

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

public interface IReceptManage extends ICoreBillBase
{
    public ReceptManageCollection getReceptManageCollection() throws BOSException;
    public ReceptManageCollection getReceptManageCollection(EntityViewInfo view) throws BOSException;
    public ReceptManageCollection getReceptManageCollection(String oql) throws BOSException;
    public ReceptManageInfo getReceptManageInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ReceptManageInfo getReceptManageInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ReceptManageInfo getReceptManageInfo(String oql) throws BOSException, EASBizException;
}