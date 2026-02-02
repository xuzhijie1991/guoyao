package com.kingdee.eas.custom.businessbills;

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

public interface ITenantContractEntry extends ICoreBillEntryBase
{
    public TenantContractEntryInfo getTenantContractEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public TenantContractEntryInfo getTenantContractEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public TenantContractEntryInfo getTenantContractEntryInfo(String oql) throws BOSException, EASBizException;
    public TenantContractEntryCollection getTenantContractEntryCollection() throws BOSException;
    public TenantContractEntryCollection getTenantContractEntryCollection(EntityViewInfo view) throws BOSException;
    public TenantContractEntryCollection getTenantContractEntryCollection(String oql) throws BOSException;
}