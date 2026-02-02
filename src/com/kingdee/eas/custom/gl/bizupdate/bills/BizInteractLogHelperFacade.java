package com.kingdee.eas.custom.gl.bizupdate.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.gl.bizupdate.bills.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class BizInteractLogHelperFacade extends AbstractBizCtrl implements IBizInteractLogHelperFacade
{
    public BizInteractLogHelperFacade()
    {
        super();
        registerInterface(IBizInteractLogHelperFacade.class, this);
    }
    public BizInteractLogHelperFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IBizInteractLogHelperFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("0F5712D5");
    }
    private BizInteractLogHelperFacadeController getController() throws BOSException
    {
        return (BizInteractLogHelperFacadeController)getBizController();
    }
    /**
     *业务系统交互日志处理类-User defined method
     *@param bizSysNo 业务系统编码
     *@param bizMethodNo 业务方法编码
     *@param tranNo 交易码
     *@param data 报文
     *@param state 环节
     */
    public void deal(String bizSysNo, String bizMethodNo, String tranNo, String data, int state) throws BOSException, EASBizException
    {
        try {
            getController().deal(getContext(), bizSysNo, bizMethodNo, tranNo, data, state);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}