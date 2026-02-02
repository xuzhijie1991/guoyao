package com.kingdee.eas.custom.gl.customer;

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

public interface ICustomerNameChange extends ICoreBillBase
{
    public CustomerNameChangeCollection getCustomerNameChangeCollection() throws BOSException;
    public CustomerNameChangeCollection getCustomerNameChangeCollection(EntityViewInfo view) throws BOSException;
    public CustomerNameChangeCollection getCustomerNameChangeCollection(String oql) throws BOSException;
    public CustomerNameChangeInfo getCustomerNameChangeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public CustomerNameChangeInfo getCustomerNameChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public CustomerNameChangeInfo getCustomerNameChangeInfo(String oql) throws BOSException, EASBizException;
}