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

public interface IContractChange extends ICoreBillBase
{
    public ContractChangeCollection getContractChangeCollection() throws BOSException;
    public ContractChangeCollection getContractChangeCollection(EntityViewInfo view) throws BOSException;
    public ContractChangeCollection getContractChangeCollection(String oql) throws BOSException;
    public ContractChangeInfo getContractChangeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ContractChangeInfo getContractChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ContractChangeInfo getContractChangeInfo(String oql) throws BOSException, EASBizException;
    public void genByContractDiff(TenantContractInfo oldContract, TenantContractInfo newContract) throws BOSException;
}