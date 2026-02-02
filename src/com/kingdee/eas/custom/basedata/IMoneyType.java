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

public interface IMoneyType extends IDataBase
{
    public MoneyTypeInfo getMoneyTypeInfo(IObjectPK pk) throws BOSException, EASBizException;
    public MoneyTypeInfo getMoneyTypeInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public MoneyTypeInfo getMoneyTypeInfo(String oql) throws BOSException, EASBizException;
    public MoneyTypeCollection getMoneyTypeCollection() throws BOSException;
    public MoneyTypeCollection getMoneyTypeCollection(EntityViewInfo view) throws BOSException;
    public MoneyTypeCollection getMoneyTypeCollection(String oql) throws BOSException;
}