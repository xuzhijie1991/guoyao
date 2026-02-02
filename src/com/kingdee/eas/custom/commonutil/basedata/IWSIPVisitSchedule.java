package com.kingdee.eas.custom.commonutil.basedata;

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

public interface IWSIPVisitSchedule extends ICoreBillBase
{
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection() throws BOSException;
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection(EntityViewInfo view) throws BOSException;
    public WSIPVisitScheduleCollection getWSIPVisitScheduleCollection(String oql) throws BOSException;
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(IObjectPK pk) throws BOSException, EASBizException;
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public WSIPVisitScheduleInfo getWSIPVisitScheduleInfo(String oql) throws BOSException, EASBizException;
}