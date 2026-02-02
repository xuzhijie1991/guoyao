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

public interface IBankAccount extends IDataBase
{
    public BankAccountInfo getBankAccountInfo(IObjectPK pk) throws BOSException, EASBizException;
    public BankAccountInfo getBankAccountInfo(IObjectPK pk, SelectorItemCollection selector) throws BOSException, EASBizException;
    public BankAccountInfo getBankAccountInfo(String oql) throws BOSException, EASBizException;
    public BankAccountCollection getBankAccountCollection() throws BOSException;
    public BankAccountCollection getBankAccountCollection(EntityViewInfo view) throws BOSException;
    public BankAccountCollection getBankAccountCollection(String oql) throws BOSException;
}