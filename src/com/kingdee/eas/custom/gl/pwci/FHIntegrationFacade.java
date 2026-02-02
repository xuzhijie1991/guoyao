package com.kingdee.eas.custom.gl.pwci;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.eas.custom.gl.pwci.*;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class FHIntegrationFacade extends AbstractBizCtrl implements IFHIntegrationFacade
{
    public FHIntegrationFacade()
    {
        super();
        registerInterface(IFHIntegrationFacade.class, this);
    }
    public FHIntegrationFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IFHIntegrationFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("434D7A1C");
    }
    private FHIntegrationFacadeController getController() throws BOSException
    {
        return (FHIntegrationFacadeController)getBizController();
    }
    /**
     *凭证明细账-User defined method
     *@param json json
     *@param transactionCode 交易码
     *@return
     */
    public String voucherSub(String json, String transactionCode) throws BOSException, EASBizException
    {
        try {
            return getController().voucherSub(getContext(), json, transactionCode);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *接口日志-User defined method
     *@param interfaceType 接口类型
     *@param requestMsg 请求参数
     *@param responseMsg 响应报文
     *@param isSuccess 是否成功
     */
    public void addLog(String interfaceType, String requestMsg, String responseMsg, boolean isSuccess) throws BOSException
    {
        try {
            getController().addLog(getContext(), interfaceType, requestMsg, responseMsg, isSuccess);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}