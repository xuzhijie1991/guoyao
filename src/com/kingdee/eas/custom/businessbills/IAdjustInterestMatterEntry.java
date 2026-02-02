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

public interface IAdjustInterestMatterEntry extends ICoreBillEntryBase
{
    public AdjustInterestMatterEntryInfo getAdjustInterestMatterEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public AdjustInterestMatterEntryInfo getAdjustInterestMatterEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public AdjustInterestMatterEntryInfo getAdjustInterestMatterEntryInfo(String oql) throws BOSException, EASBizException;
    public AdjustInterestMatterEntryCollection getAdjustInterestMatterEntryCollection() throws BOSException;
    public AdjustInterestMatterEntryCollection getAdjustInterestMatterEntryCollection(EntityViewInfo view) throws BOSException;
    public AdjustInterestMatterEntryCollection getAdjustInterestMatterEntryCollection(String oql) throws BOSException;
}