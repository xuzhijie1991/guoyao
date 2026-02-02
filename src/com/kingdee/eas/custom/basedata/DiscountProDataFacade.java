package com.kingdee.eas.custom.basedata;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.basedata.app.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class DiscountProDataFacade extends AbstractBizCtrl implements IDiscountProDataFacade
{
    public DiscountProDataFacade()
    {
        super();
        registerInterface(IDiscountProDataFacade.class, this);
    }
    public DiscountProDataFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IDiscountProDataFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("896B6B48");
    }
    private DiscountProDataFacadeController getController() throws BOSException
    {
        return (DiscountProDataFacadeController)getBizController();
    }
    /**
     *历史合同只需要将对应的收入合并，然后保存为一条特殊的合同记录（使用特定标记规避其他逻辑）-User defined method
     */
    public void data4OldTenantContract() throws BOSException, EASBizException
    {
        try {
            getController().data4OldTenantContract(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *新合同需要将对应的现金流合并，然后保存为一条特殊的合同记录（使用特定标记规避其他逻辑），之后调用对应的收入分布测算逻辑，保存新信息-User defined method
     */
    public void data4NewTenantContract() throws BOSException, EASBizException
    {
        try {
            getController().data4NewTenantContract(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}