package com.kingdee.eas.custom.budgetmanaement.backfacade;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IbudgetMidDataFacade extends IBizCtrl
{
    public void incomeChecker() throws BOSException;
    public void incomeHandle() throws BOSException;
}