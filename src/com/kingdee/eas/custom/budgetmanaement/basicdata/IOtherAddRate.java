package com.kingdee.eas.custom.budgetmanaement.basicdata;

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

public interface IOtherAddRate extends IDataBase
{
    public OtherAddRateInfo getOtherAddRateInfo(IObjectPK pk) throws BOSException, EASBizException;
    public OtherAddRateInfo getOtherAddRateInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public OtherAddRateInfo getOtherAddRateInfo(String oql) throws BOSException, EASBizException;
    public OtherAddRateCollection getOtherAddRateCollection() throws BOSException;
    public OtherAddRateCollection getOtherAddRateCollection(EntityViewInfo view) throws BOSException;
    public OtherAddRateCollection getOtherAddRateCollection(String oql) throws BOSException;
}