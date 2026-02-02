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

public interface ISettlementType extends IDataBase
{
    public SettlementTypeInfo getSettlementTypeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public SettlementTypeInfo getSettlementTypeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public SettlementTypeInfo getSettlementTypeInfo(String oql) throws BOSException, EASBizException;
    public SettlementTypeCollection getSettlementTypeCollection() throws BOSException;
    public SettlementTypeCollection getSettlementTypeCollection(EntityViewInfo view) throws BOSException;
    public SettlementTypeCollection getSettlementTypeCollection(String oql) throws BOSException;
}