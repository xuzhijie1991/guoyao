package com.kingdee.eas.custom.gl.bizupdate.bills;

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

public interface IBizInteractLog extends ICoreBillBase
{
    public BizInteractLogCollection getBizInteractLogCollection() throws BOSException;
    public BizInteractLogCollection getBizInteractLogCollection(EntityViewInfo view) throws BOSException;
    public BizInteractLogCollection getBizInteractLogCollection(String oql) throws BOSException;
    public BizInteractLogInfo getBizInteractLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BizInteractLogInfo getBizInteractLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BizInteractLogInfo getBizInteractLogInfo(String oql) throws BOSException, EASBizException;
}