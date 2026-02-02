package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.BOSException;
//import com.kingdee.bos.metadata.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;
import com.kingdee.bos.Context;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import java.util.Set;
import com.kingdee.bos.framework.*;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public interface IDegitalElecInvoiceFacade extends IBizCtrl
{
    public JSONObject invoiceApply2XH(String bizID, String json) throws BOSException;
    public JSONObject invoiceApply2XHBatch(String bizID, String json) throws BOSException;
    public JSONObject invoiceApply2XHFront(Set billIdSet) throws BOSException;
    public JSONObject redConfirm2XH(String bizID, String json) throws BOSException;
    public JSONObject redConfirm2XHFront(Set billIdSet) throws BOSException;
    public JSONObject redConfirm2XHBatch(String bizID, String jsonArr) throws BOSException;
    public JSONObject invoiceApply2XHWithDraw(String bizID, String json) throws BOSException;
    public JSONObject invoiceApply2XHWithDrawBatch(String bizID, String json) throws BOSException;
    public JSONObject invoiceApply2XHWithDrawFront(Set billSet) throws BOSException;
    public void redConfirm2XHRevoke(JSONObject jsonObj) throws BOSException;
    public Map redConfirm2XHRevokeFront(Set billIdSet) throws BOSException;
    public void botpMakeInvoiceOfXH(String params) throws BOSException;
    public String callXH(String type, String params) throws BOSException;
}