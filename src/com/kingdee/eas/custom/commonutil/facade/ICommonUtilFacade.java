package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.io.File;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public interface ICommonUtilFacade extends IBizCtrl
{
    public void checkMulCalls(int limit) throws BOSException, EASBizException;
    public void checkRomoteLocate() throws BOSException, EASBizException;
    public String getCurrentTimeStamp() throws BOSException;
    public void addLog(String interfaceType, String eleasingCode, String requestStr, String responseStr, boolean isSuccess, String remark) throws BOSException;
    public void sendMsg(String title, String body, String sender, String receiveID) throws BOSException;
    public String getCustomNum(IObjectValue model, int ws) throws BOSException, EASBizException;
    public String getTxtContents(String filePath) throws BOSException, EASBizException;
    public void downloadTxt(File file, String filepath) throws BOSException, EASBizException;
    public void callbackLogOfFail(String eleasingCode, String msg) throws BOSException;
    public JSONObject batchCall(String type, ArrayList logIds) throws BOSException;
}