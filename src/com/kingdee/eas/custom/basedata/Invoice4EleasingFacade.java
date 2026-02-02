package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class Invoice4EleasingFacade extends AbstractBizCtrl implements IInvoice4EleasingFacade
{
    public Invoice4EleasingFacade()
    {
        super();
        registerInterface(IInvoice4EleasingFacade.class, this);
    }
    public Invoice4EleasingFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IInvoice4EleasingFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("2FAB29BB");
    }
    private Invoice4EleasingFacadeController getController() throws BOSException
    {
        return (Invoice4EleasingFacadeController)getBizController();
    }
    /**
     *[description][%description][invokedemo]new Invoice4EleasingFacade().creatMakeInvoiceReq(JsonString,new Date());[%invokedemo][returndesc]调用结果，可以直接返回“是否成功”，也可以返回对应要求格式的Json字符串。[%returndesc]-User defined method
     *@param data 接口传递数据，Json字符串格式。
     *@param timeStamp 时间戳，防止重复请求
     *@param isEncrypt 传输数据是否加密控制
     *@param eleasingCode 用于标识业务唯一请求的字段数据
     *@param bizSysNo 业务系统编码
     *@return
     */
    public String creatMakeInvoiceReq(String data, String timeStamp, boolean isEncrypt, String eleasingCode, String bizSysNo) throws BOSException, EASBizException
    {
        try {
            return getController().creatMakeInvoiceReq(getContext(), data, timeStamp, isEncrypt, eleasingCode, bizSysNo);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}