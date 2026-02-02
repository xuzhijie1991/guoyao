package com.kingdee.eas.custom.simplytools.vouchercheck;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import java.sql.Connection;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public interface IVoucherCheckFacade extends IBizCtrl
{
    public String voucherCheck(String jsonStr) throws BOSException;
    public String checkHead(Connection srcConnection, Connection destConnection, String jsonStr) throws BOSException;
    public String formatResponse(String msg, boolean isSuccess) throws BOSException;
}