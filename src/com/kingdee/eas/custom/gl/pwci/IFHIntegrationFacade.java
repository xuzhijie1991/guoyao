package com.kingdee.eas.custom.gl.pwci;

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

public interface IFHIntegrationFacade extends IBizCtrl
{
    public String voucherSub(String json, String transactionCode) throws BOSException, EASBizException;
    public void addLog(String interfaceType, String requestMsg, String responseMsg, boolean isSuccess) throws BOSException;
}