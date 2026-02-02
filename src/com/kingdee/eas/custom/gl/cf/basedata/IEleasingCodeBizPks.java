package com.kingdee.eas.custom.gl.cf.basedata;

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

public interface IEleasingCodeBizPks extends ICoreBillBase
{
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection() throws BOSException;
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection(EntityViewInfo view) throws BOSException;
    public EleasingCodeBizPksCollection getEleasingCodeBizPksCollection(String oql) throws BOSException;
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(IObjectPK pk) throws BOSException, EASBizException;
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public EleasingCodeBizPksInfo getEleasingCodeBizPksInfo(String oql) throws BOSException, EASBizException;
}