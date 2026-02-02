package com.kingdee.eas.custom.gl.dei.tool;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.util.Map;
import java.lang.String;
import java.util.Set;
import com.kingdee.eas.custom.gl.dei.tool.app.*;
import com.kingdee.bos.framework.*;
import com.alibaba.fastjson.JSONObject;
import com.kingdee.bos.util.*;

public class DegitalElecInvoiceFacade extends AbstractBizCtrl implements IDegitalElecInvoiceFacade
{
    public DegitalElecInvoiceFacade()
    {
        super();
        registerInterface(IDegitalElecInvoiceFacade.class, this);
    }
    public DegitalElecInvoiceFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IDegitalElecInvoiceFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("F6EB9F92");
    }
    private DegitalElecInvoiceFacadeController getController() throws BOSException
    {
        return (DegitalElecInvoiceFacadeController)getBizController();
    }
    /**
     *开票申请单-User defined method
     *@param bizID 任务ID
     *@param json json对象
     *@return
     */
    public JSONObject invoiceApply2XH(String bizID, String json) throws BOSException
    {
        try {
            return getController().invoiceApply2XH(getContext(), bizID, json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发票申请单批量-User defined method
     *@param bizID 任务ID
     *@param json JSON对象
     *@return
     */
    public JSONObject invoiceApply2XHBatch(String bizID, String json) throws BOSException
    {
        try {
            return getController().invoiceApply2XHBatch(getContext(), bizID, json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *开票申请单前台推送-User defined method
     *@param billIdSet 开票申请单集合
     *@return
     */
    public JSONObject invoiceApply2XHFront(Set billIdSet) throws BOSException
    {
        try {
            return getController().invoiceApply2XHFront(getContext(), billIdSet);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *红字确认单-User defined method
     *@param bizID 任务ID
     *@param json json对象
     *@return
     */
    public JSONObject redConfirm2XH(String bizID, String json) throws BOSException
    {
        try {
            return getController().redConfirm2XH(getContext(), bizID, json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *红字确认单前台推送-User defined method
     *@param billIdSet 单据ID集合
     *@return
     */
    public JSONObject redConfirm2XHFront(Set billIdSet) throws BOSException
    {
        try {
            return getController().redConfirm2XHFront(getContext(), billIdSet);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *红字确认单批量-User defined method
     *@param bizID 任务ID
     *@param jsonArr json数组
     *@return
     */
    public JSONObject redConfirm2XHBatch(String bizID, String jsonArr) throws BOSException
    {
        try {
            return getController().redConfirm2XHBatch(getContext(), bizID, jsonArr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *发票申请单撤回-User defined method
     *@param bizID 任务ID
     *@param json json对象
     *@return
     */
    public JSONObject invoiceApply2XHWithDraw(String bizID, String json) throws BOSException
    {
        try {
            return getController().invoiceApply2XHWithDraw(getContext(), bizID, json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *开票申请单撤回批量-User defined method
     *@param bizID 任务ID
     *@param json JSON对象
     *@return
     */
    public JSONObject invoiceApply2XHWithDrawBatch(String bizID, String json) throws BOSException
    {
        try {
            return getController().invoiceApply2XHWithDrawBatch(getContext(), bizID, json);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *撤回开票-User defined method
     *@param billSet 单据ID集合
     *@return
     */
    public JSONObject invoiceApply2XHWithDrawFront(Set billSet) throws BOSException
    {
        try {
            return getController().invoiceApply2XHWithDrawFront(getContext(), billSet);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *红字确认单撤销-User defined method
     *@param jsonObj JSON对象
     */
    public void redConfirm2XHRevoke(JSONObject jsonObj) throws BOSException
    {
        try {
            getController().redConfirm2XHRevoke(getContext(), jsonObj);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *红字确认单前台撤销-User defined method
     *@param billIdSet 单据ID集合
     *@return
     */
    public Map redConfirm2XHRevokeFront(Set billIdSet) throws BOSException
    {
        try {
            return getController().redConfirm2XHRevokeFront(getContext(), billIdSet);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *根据星瀚发票信息落库EAS-User defined method
     *@param params 参数
     */
    public void botpMakeInvoiceOfXH(String params) throws BOSException
    {
        try {
            getController().botpMakeInvoiceOfXH(getContext(), params);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *推送星瀚-User defined method
     *@param type 操作类型
     *@param params 参数
     *@return
     */
    public String callXH(String type, String params) throws BOSException
    {
        try {
            return getController().callXH(getContext(), type, params);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}