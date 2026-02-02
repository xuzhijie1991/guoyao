package com.kingdee.eas.custom.simplytools.vouchercheck;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.eas.custom.simplytools.vouchercheck.app.*;
import com.kingdee.bos.Context;
import java.sql.Connection;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class VoucherCheckFacade extends AbstractBizCtrl implements IVoucherCheckFacade
{
    public VoucherCheckFacade()
    {
        super();
        registerInterface(IVoucherCheckFacade.class, this);
    }
    public VoucherCheckFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IVoucherCheckFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("EBE33204");
    }
    private VoucherCheckFacadeController getController() throws BOSException
    {
        return (VoucherCheckFacadeController)getBizController();
    }
    /**
     *凭证核准-User defined method
     *@param jsonStr json字符串
     *@return
     */
    public String voucherCheck(String jsonStr) throws BOSException
    {
        try {
            return getController().voucherCheck(getContext(), jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *凭证表头核对-User defined method
     *@param srcConnection 源数据库
     *@param destConnection 目标数据库连接
     *@param jsonStr jsonStr
     *@return
     */
    public String checkHead(Connection srcConnection, Connection destConnection, String jsonStr) throws BOSException
    {
        try {
            return getController().checkHead(getContext(), srcConnection, destConnection, jsonStr);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *格式化响应报文-User defined method
     *@param msg 具体内容
     *@param isSuccess 是否成功
     *@return
     */
    public String formatResponse(String msg, boolean isSuccess) throws BOSException
    {
        try {
            return getController().formatResponse(getContext(), msg, isSuccess);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}