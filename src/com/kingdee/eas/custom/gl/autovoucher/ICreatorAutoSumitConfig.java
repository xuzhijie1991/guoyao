package com.kingdee.eas.custom.gl.autovoucher;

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

public interface ICreatorAutoSumitConfig extends ICoreBillBase
{
    public CreatorAutoSumitConfigCollection getCreatorAutoSumitConfigCollection() throws BOSException;
    public CreatorAutoSumitConfigCollection getCreatorAutoSumitConfigCollection(EntityViewInfo view) throws BOSException;
    public CreatorAutoSumitConfigCollection getCreatorAutoSumitConfigCollection(String oql) throws BOSException;
    public CreatorAutoSumitConfigInfo getCreatorAutoSumitConfigInfo(IObjectPK pk) throws BOSException, EASBizException;
    public CreatorAutoSumitConfigInfo getCreatorAutoSumitConfigInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public CreatorAutoSumitConfigInfo getCreatorAutoSumitConfigInfo(String oql) throws BOSException, EASBizException;
}