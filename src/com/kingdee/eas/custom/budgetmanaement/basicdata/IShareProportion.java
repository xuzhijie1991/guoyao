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

public interface IShareProportion extends IDataBase
{
    public ShareProportionInfo getShareProportionInfo(IObjectPK pk) throws BOSException, EASBizException;
    public ShareProportionInfo getShareProportionInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public ShareProportionInfo getShareProportionInfo(String oql) throws BOSException, EASBizException;
    public ShareProportionCollection getShareProportionCollection() throws BOSException;
    public ShareProportionCollection getShareProportionCollection(EntityViewInfo view) throws BOSException;
    public ShareProportionCollection getShareProportionCollection(String oql) throws BOSException;
}