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

public interface IContractBill extends ICoreBillBase
{
    public ContractBillCollection getContractBillCollection() throws BOSException;
    public ContractBillCollection getContractBillCollection(EntityViewInfo view) throws BOSException;
    public ContractBillCollection getContractBillCollection(String oql) throws BOSException;
    public ContractBillInfo getContractBillInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ContractBillInfo getContractBillInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ContractBillInfo getContractBillInfo(String oql) throws BOSException, EASBizException;
}