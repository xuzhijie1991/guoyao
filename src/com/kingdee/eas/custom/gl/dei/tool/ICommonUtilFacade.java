package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public interface ICommonUtilFacade extends IBizCtrl
{
    public JSONObject getTemplateJson(String templateNum) throws BOSException;
    public void test(String param) throws BOSException, EASBizException;
    public String getAccessToken(boolean isCurrentUser) throws BOSException;
    public void callEleasingFun(ArrayList invoiceIDList) throws BOSException, EASBizException;
}