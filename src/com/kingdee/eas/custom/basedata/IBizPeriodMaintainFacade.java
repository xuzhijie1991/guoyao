package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface IBizPeriodMaintainFacade extends IBizCtrl
{
    public String bizPeriodMaintain() throws BOSException, EASBizException;
    public String glUpdateIncomeData() throws BOSException;
    public String adjInterest() throws BOSException, EASBizException;
    public String incomeComput() throws BOSException, EASBizException;
    public String redoLogforBank() throws BOSException, EASBizException;
    public void redoInterfaceLog() throws BOSException;
    public void redoInvoiceResponse(int preDayNumber) throws BOSException, EASBizException;
    public void redoPrintBillResponse(int preDayNumber) throws BOSException;
}