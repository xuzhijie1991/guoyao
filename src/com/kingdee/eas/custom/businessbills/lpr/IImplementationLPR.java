package com.kingdee.eas.custom.businessbills.lpr;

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

public interface IImplementationLPR extends ICoreBillBase
{
    public ImplementationLPRCollection getImplementationLPRCollection() throws BOSException;
    public ImplementationLPRCollection getImplementationLPRCollection(EntityViewInfo view) throws BOSException;
    public ImplementationLPRCollection getImplementationLPRCollection(String oql) throws BOSException;
    public ImplementationLPRInfo getImplementationLPRInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ImplementationLPRInfo getImplementationLPRInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ImplementationLPRInfo getImplementationLPRInfo(String oql) throws BOSException, EASBizException;
}