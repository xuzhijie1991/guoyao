package com.kingdee.eas.custom.bills;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IIncomeConfirmCacheTaskFacade extends IBizCtrl
{
    public String taskCache() throws BOSException;
    public void debitMappingCache(IObjectValue model) throws BOSException;
    public String debitMappingCheck(String offset, boolean isForceUpdate) throws BOSException;
}