package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.eas.custom.gl.dei.tool.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public class CommonUtilFacade extends AbstractBizCtrl implements ICommonUtilFacade
{
    public CommonUtilFacade()
    {
        super();
        registerInterface(ICommonUtilFacade.class, this);
    }
    public CommonUtilFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ICommonUtilFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("40073CB3");
    }
    private CommonUtilFacadeController getController() throws BOSException
    {
        return (CommonUtilFacadeController)getBizController();
    }
    /**
     *[description][%description][invokedemo][%invokedemo][returndesc]JSON对象[%returndesc]-User defined method
     *@param templateNum 模板编码
     *@return
     */
    public JSONObject getTemplateJson(String templateNum) throws BOSException
    {
        try {
            return getController().getTemplateJson(getContext(), templateNum);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *测试-User defined method
     *@param param 参数
     */
    public void test(String param) throws BOSException, EASBizException
    {
        try {
            getController().test(getContext(), param);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取TOKEN-User defined method
     *@param isCurrentUser 是否当前用户
     *@return
     */
    public String getAccessToken(boolean isCurrentUser) throws BOSException
    {
        try {
            return getController().getAccessToken(getContext(), isCurrentUser);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *回传发票信息-User defined method
     *@param invoiceIDList 发票ID集合
     */
    public void callEleasingFun(ArrayList invoiceIDList) throws BOSException, EASBizException
    {
        try {
            getController().callEleasingFun(getContext(), invoiceIDList);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}