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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.eas.framework.ICoreBillBase;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface IAppendTax extends ICoreBillBase
{
    public AppendTaxCollection getAppendTaxCollection() throws BOSException;
    public AppendTaxCollection getAppendTaxCollection(EntityViewInfo view) throws BOSException;
    public AppendTaxCollection getAppendTaxCollection(String oql) throws BOSException;
    public AppendTaxInfo getAppendTaxInfo(IObjectPK pk) throws BOSException, EASBizException;
    public AppendTaxInfo getAppendTaxInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public AppendTaxInfo getAppendTaxInfo(String oql) throws BOSException, EASBizException;
}