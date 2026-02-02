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

public interface IContractsManager extends ICoreBillBase
{
    public ContractsManagerCollection getContractsManagerCollection() throws BOSException;
    public ContractsManagerCollection getContractsManagerCollection(EntityViewInfo view) throws BOSException;
    public ContractsManagerCollection getContractsManagerCollection(String oql) throws BOSException;
    public ContractsManagerInfo getContractsManagerInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ContractsManagerInfo getContractsManagerInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ContractsManagerInfo getContractsManagerInfo(String oql) throws BOSException, EASBizException;
}