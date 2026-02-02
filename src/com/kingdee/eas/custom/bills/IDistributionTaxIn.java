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

public interface IDistributionTaxIn extends ICoreBillBase
{
    public DistributionTaxInCollection getDistributionTaxInCollection() throws BOSException;
    public DistributionTaxInCollection getDistributionTaxInCollection(EntityViewInfo view) throws BOSException;
    public DistributionTaxInCollection getDistributionTaxInCollection(String oql) throws BOSException;
    public DistributionTaxInInfo getDistributionTaxInInfo(IObjectPK pk) throws BOSException, EASBizException;
    public DistributionTaxInInfo getDistributionTaxInInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public DistributionTaxInInfo getDistributionTaxInInfo(String oql) throws BOSException, EASBizException;
}