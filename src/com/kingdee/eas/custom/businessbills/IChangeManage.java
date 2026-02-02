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

public interface IChangeManage extends ICoreBillBase
{
    public ChangeManageCollection getChangeManageCollection() throws BOSException;
    public ChangeManageCollection getChangeManageCollection(EntityViewInfo view) throws BOSException;
    public ChangeManageCollection getChangeManageCollection(String oql) throws BOSException;
    public ChangeManageInfo getChangeManageInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ChangeManageInfo getChangeManageInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ChangeManageInfo getChangeManageInfo(String oql) throws BOSException, EASBizException;
    public IObjectPK genChangeMange(TenantContractInfo _tinfo, ContractChangeTypeEnum changeType, String srcId, String logId, boolean needCalIncome) throws BOSException;
}