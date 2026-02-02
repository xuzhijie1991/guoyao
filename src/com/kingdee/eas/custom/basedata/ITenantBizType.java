package com.kingdee.eas.custom.basedata;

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
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface ITenantBizType extends IDataBase
{
    public TenantBizTypeInfo getTenantBizTypeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public TenantBizTypeInfo getTenantBizTypeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public TenantBizTypeInfo getTenantBizTypeInfo(String oql) throws BOSException, EASBizException;
    public TenantBizTypeCollection getTenantBizTypeCollection() throws BOSException;
    public TenantBizTypeCollection getTenantBizTypeCollection(EntityViewInfo view) throws BOSException;
    public TenantBizTypeCollection getTenantBizTypeCollection(String oql) throws BOSException;
}