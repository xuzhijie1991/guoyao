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
import com.kingdee.eas.framework.IDataBase;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.metadata.entity.SelectorItemCollection;
import com.kingdee.bos.util.*;

public interface ICommonLog extends IDataBase
{
    public CommonLogInfo getCommonLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public CommonLogInfo getCommonLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public CommonLogInfo getCommonLogInfo(String oql) throws BOSException, EASBizException;
    public CommonLogCollection getCommonLogCollection() throws BOSException;
    public CommonLogCollection getCommonLogCollection(EntityViewInfo view) throws BOSException;
    public CommonLogCollection getCommonLogCollection(String oql) throws BOSException;
}