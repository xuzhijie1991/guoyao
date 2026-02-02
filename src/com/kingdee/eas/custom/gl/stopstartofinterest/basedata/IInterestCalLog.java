package com.kingdee.eas.custom.gl.stopstartofinterest.basedata;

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

public interface IInterestCalLog extends IDataBase
{
    public InterestCalLogInfo getInterestCalLogInfo(IObjectPK pk) throws BOSException, EASBizException;
    public InterestCalLogInfo getInterestCalLogInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public InterestCalLogInfo getInterestCalLogInfo(String oql) throws BOSException, EASBizException;
    public InterestCalLogCollection getInterestCalLogCollection() throws BOSException;
    public InterestCalLogCollection getInterestCalLogCollection(EntityViewInfo view) throws BOSException;
    public InterestCalLogCollection getInterestCalLogCollection(String oql) throws BOSException;
}