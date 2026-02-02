package com.kingdee.eas.custom.gl.ebd;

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

public interface ITradingAndcounteract extends ICoreBillBase
{
    public TradingAndcounteractCollection getTradingAndcounteractCollection() throws BOSException;
    public TradingAndcounteractCollection getTradingAndcounteractCollection(EntityViewInfo view) throws BOSException;
    public TradingAndcounteractCollection getTradingAndcounteractCollection(String oql) throws BOSException;
    public TradingAndcounteractInfo getTradingAndcounteractInfo(IObjectPK pk) throws BOSException, EASBizException;
    public TradingAndcounteractInfo getTradingAndcounteractInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public TradingAndcounteractInfo getTradingAndcounteractInfo(String oql) throws BOSException, EASBizException;
}