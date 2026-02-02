package com.kingdee.eas.custom.gl.bizupdate.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.gl.bizupdate.basedata.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public class BizUpdateFacade extends AbstractBizCtrl implements IBizUpdateFacade
{
    public BizUpdateFacade()
    {
        super();
        registerInterface(IBizUpdateFacade.class, this);
    }
    public BizUpdateFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IBizUpdateFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("37798659");
    }
    private BizUpdateFacadeController getController() throws BOSException
    {
        return (BizUpdateFacadeController)getBizController();
    }
    /**
     *清除税务日志大文本-User defined method
     */
    public void clearBigLog4Invoice() throws BOSException
    {
        try {
            getController().clearBigLog4Invoice(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *回调业务系统-User defined method
     *@param bizSysNo 业务系统编码
     *@param jsonObj JSON对象
     *@return
     */
    public String callbackBiz(String bizSysNo, JSONObject jsonObj) throws BOSException, EASBizException
    {
        try {
            return getController().callbackBiz(getContext(), bizSysNo, jsonObj);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发票压力测试-User defined method
     *@param times 次数
     *@param isSDP 是否数电票
     *@return
     */
    public String stressTestOfInvoice(int times, boolean isSDP) throws BOSException
    {
        try {
            return getController().stressTestOfInvoice(getContext(), times, isSDP);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *新发票回传接口-User defined method
     *@param preDayNumber 前几天
     */
    public void newInvocieReturn(int preDayNumber) throws BOSException, EASBizException
    {
        try {
            getController().newInvocieReturn(getContext(), preDayNumber);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *新收据回传-User defined method
     *@param preDayNumber 前几天
     */
    public void newPrintReturn(int preDayNumber) throws BOSException, EASBizException
    {
        try {
            getController().newPrintReturn(getContext(), preDayNumber);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *处理明细-User defined method
     *@param bizSysNo 来源系统编码
     */
    public void dealWork(String bizSysNo) throws BOSException, EASBizException
    {
        try {
            getController().dealWork(getContext(), bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *处理税务报文-User defined method
     *@param bizSysNo 来源系统编码
     */
    public void runData(String bizSysNo) throws BOSException, EASBizException
    {
        try {
            getController().runData(getContext(), bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}