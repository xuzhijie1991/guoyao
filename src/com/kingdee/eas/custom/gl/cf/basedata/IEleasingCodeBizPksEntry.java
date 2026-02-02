package com.kingdee.eas.custom.gl.cf.basedata;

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

public interface IEleasingCodeBizPksEntry extends ICoreBillEntryBase
{
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public EleasingCodeBizPksEntryInfo getEleasingCodeBizPksEntryInfo(String oql) throws BOSException, EASBizException;
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection() throws BOSException;
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection(EntityViewInfo view) throws BOSException;
    public EleasingCodeBizPksEntryCollection getEleasingCodeBizPksEntryCollection(String oql) throws BOSException;
}