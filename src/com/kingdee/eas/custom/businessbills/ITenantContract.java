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

public interface ITenantContract extends ICoreBillBase
{
    public TenantContractCollection getTenantContractCollection() throws BOSException;
    public TenantContractCollection getTenantContractCollection(EntityViewInfo view) throws BOSException;
    public TenantContractCollection getTenantContractCollection(String oql) throws BOSException;
    public TenantContractInfo getTenantContractInfo(IObjectPK pk) throws BOSException, EASBizException;
    public TenantContractInfo getTenantContractInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public TenantContractInfo getTenantContractInfo(String oql) throws BOSException, EASBizException;
    public IObjectPK sysContract(TenantContractInfo info, String logId) throws BOSException, EASBizException;
    public IObjectPK start(TenantContractInfo info, String logId) throws BOSException, EASBizException;
    public IObjectPK change(TenantContractInfo info, ContractChangeTypeEnum changeType, String logId) throws BOSException, EASBizException;
    public void interestChange(TenantContractInfo info, String logId) throws BOSException, EASBizException;
}