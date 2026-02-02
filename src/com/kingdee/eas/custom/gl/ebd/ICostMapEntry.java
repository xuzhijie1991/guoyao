package com.kingdee.eas.custom.gl.ebd;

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

public interface ICostMapEntry extends ICoreBillEntryBase
{
    public CostMapEntryInfo getCostMapEntryInfo(IObjectPK pk) throws BOSException, EASBizException;
    public CostMapEntryInfo getCostMapEntryInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public CostMapEntryInfo getCostMapEntryInfo(String oql) throws BOSException, EASBizException;
    public CostMapEntryCollection getCostMapEntryCollection() throws BOSException;
    public CostMapEntryCollection getCostMapEntryCollection(EntityViewInfo view) throws BOSException;
    public CostMapEntryCollection getCostMapEntryCollection(String oql) throws BOSException;
}