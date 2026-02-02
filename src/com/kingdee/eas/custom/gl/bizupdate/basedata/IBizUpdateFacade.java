package com.kingdee.eas.custom.gl.bizupdate.basedata;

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
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public interface IBizUpdateFacade extends IBizCtrl
{
    public void clearBigLog4Invoice() throws BOSException;
    public String callbackBiz(String bizSysNo, JSONObject jsonObj) throws BOSException, EASBizException;
    public String stressTestOfInvoice(int times, boolean isSDP) throws BOSException;
    public void newInvocieReturn(int preDayNumber) throws BOSException, EASBizException;
    public void newPrintReturn(int preDayNumber) throws BOSException, EASBizException;
    public void dealWork(String bizSysNo) throws BOSException, EASBizException;
    public void runData(String bizSysNo) throws BOSException, EASBizException;
}