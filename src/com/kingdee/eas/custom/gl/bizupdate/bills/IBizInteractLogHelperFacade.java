package com.kingdee.eas.custom.gl.bizupdate.bills;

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

public interface IBizInteractLogHelperFacade extends IBizCtrl
{
    public void deal(String bizSysNo, String bizMethodNo, String tranNo, String data, int state) throws BOSException, EASBizException;
}