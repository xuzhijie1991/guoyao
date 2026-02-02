package com.kingdee.eas.custom.bills;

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

public interface IDistributionTaxInEntry extends ICoreBillEntryBase
{
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public DistributionTaxInEntryInfo getDistributionTaxInEntryInfo(String oql) throws BOSException, EASBizException;
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection() throws BOSException;
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection(EntityViewInfo view) throws BOSException;
    public DistributionTaxInEntryCollection getDistributionTaxInEntryCollection(String oql) throws BOSException;
}