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

public interface IBizPeriodSigleWay extends IDataBase
{
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BizPeriodSigleWayInfo getBizPeriodSigleWayInfo(String oql) throws BOSException, EASBizException;
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection() throws BOSException;
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection(EntityViewInfo view) throws BOSException;
    public BizPeriodSigleWayCollection getBizPeriodSigleWayCollection(String oql) throws BOSException;
}