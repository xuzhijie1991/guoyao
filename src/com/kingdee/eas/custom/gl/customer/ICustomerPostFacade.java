package com.kingdee.eas.custom.gl.customer;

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
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public interface ICustomerPostFacade extends IBizCtrl
{
    public String customerChange(String csm) throws BOSException, EASBizException;
    public void customerChangeEas(String billNumber, String csm) throws BOSException, EASBizException;
    public void addLog(String name, String requestMsg, String responseMsg, boolean isSucceed) throws BOSException;
    public void manual(IObjectValue billi) throws BOSException, EASBizException;
}