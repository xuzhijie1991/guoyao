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

public interface IInvoice4EleasingFacade extends IBizCtrl
{
    public String creatMakeInvoiceReq(String data, String timeStamp, boolean isEncrypt, String eleasingCode, String bizSysNo) throws BOSException, EASBizException;
}