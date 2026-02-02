package com.kingdee.eas.custom.commonutil.facade;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import java.util.ArrayList;
import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import java.io.File;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.commonutil.facade.app.*;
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
        return new BOSObjectType("530BBC9F");
    }
    private CommonUtilFacadeController getController() throws BOSException
    {
        return (CommonUtilFacadeController)getBizController();
    }
    /**
     *校验多次调用-User defined method
     *@param limit 间隔限制
     */
    public void checkMulCalls(int limit) throws BOSException, EASBizException
    {
        try {
            getController().checkMulCalls(getContext(), limit);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *校验是否安全模式-User defined method
     */
    public void checkRomoteLocate() throws BOSException, EASBizException
    {
        try {
            getController().checkRomoteLocate(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取当前时间戳-User defined method
     *@return
     */
    public String getCurrentTimeStamp() throws BOSException
    {
        try {
            return getController().getCurrentTimeStamp(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *添加日志-User defined method
     *@param interfaceType 接口类型
     *@param eleasingCode 交易码
     *@param requestStr 请求报文
     *@param responseStr 响应报文
     *@param isSuccess 是否成功
     *@param remark 备注
     */
    public void addLog(String interfaceType, String eleasingCode, String requestStr, String responseStr, boolean isSuccess, String remark) throws BOSException
    {
        try {
            getController().addLog(getContext(), interfaceType, eleasingCode, requestStr, responseStr, isSuccess, remark);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发送消息-User defined method
     *@param title 标题
     *@param body 消息体
     *@param sender 发送人
     *@param receiveID 接收人ID
     */
    public void sendMsg(String title, String body, String sender, String receiveID) throws BOSException
    {
        try {
            getController().sendMsg(getContext(), title, body, sender, receiveID);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取自定义编码-User defined method
     *@param model 值对象
     *@param ws 后缀位数
     *@return
     */
    public String getCustomNum(IObjectValue model, int ws) throws BOSException, EASBizException
    {
        try {
            return getController().getCustomNum(getContext(), model, ws);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *获取TXT文本内容-User defined method
     *@param filePath 文件目录
     *@return
     */
    public String getTxtContents(String filePath) throws BOSException, EASBizException
    {
        try {
            return getController().getTxtContents(getContext(), filePath);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *下载文件-User defined method
     *@param file 临时文件
     *@param filepath 文件路径
     */
    public void downloadTxt(File file, String filepath) throws BOSException, EASBizException
    {
        try {
            getController().downloadTxt(getContext(), file, filepath);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *错误回调日志记录-User defined method
     *@param eleasingCode 交易码
     *@param msg 错误日志
     */
    public void callbackLogOfFail(String eleasingCode, String msg) throws BOSException
    {
        try {
            getController().callbackLogOfFail(getContext(), eleasingCode, msg);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *批量回调日志-User defined method
     *@param type 接口类型
     *@param logIds 日志ID集合
     *@return
     */
    public JSONObject batchCall(String type, ArrayList logIds) throws BOSException
    {
        try {
            return getController().batchCall(getContext(), type, logIds);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}