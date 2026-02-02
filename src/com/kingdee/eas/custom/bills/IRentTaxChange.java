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

public interface IRentTaxChange extends ICoreBillBase
{
    public RentTaxChangeCollection getRentTaxChangeCollection() throws BOSException;
    public RentTaxChangeCollection getRentTaxChangeCollection(EntityViewInfo view) throws BOSException;
    public RentTaxChangeCollection getRentTaxChangeCollection(String oql) throws BOSException;
    public RentTaxChangeInfo getRentTaxChangeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public RentTaxChangeInfo getRentTaxChangeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public RentTaxChangeInfo getRentTaxChangeInfo(String oql) throws BOSException, EASBizException;
}