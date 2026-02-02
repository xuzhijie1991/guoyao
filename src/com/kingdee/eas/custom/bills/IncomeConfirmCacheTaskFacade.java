package com.kingdee.eas.custom.bills;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.dao.IObjectValue;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.bills.app.*;
import java.lang.String;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class IncomeConfirmCacheTaskFacade extends AbstractBizCtrl implements IIncomeConfirmCacheTaskFacade
{
    public IncomeConfirmCacheTaskFacade()
    {
        super();
        registerInterface(IIncomeConfirmCacheTaskFacade.class, this);
    }
    public IncomeConfirmCacheTaskFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IIncomeConfirmCacheTaskFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("E42438F1");
    }
    private IncomeConfirmCacheTaskFacadeController getController() throws BOSException
    {
        return (IncomeConfirmCacheTaskFacadeController)getBizController();
    }
    /**
     *缓存-User defined method
     *@return
     */
    public String taskCache() throws BOSException
    {
        try {
            return getController().taskCache(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *销项科目映射-User defined method
     *@param model 开票单model
     */
    public void debitMappingCache(IObjectValue model) throws BOSException
    {
        try {
            getController().debitMappingCache(getContext(), model);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *借方科目映射数据缓存检查-User defined method
     *@param offset 偏移天数
     *@param isForceUpdate 无视是否异常数据强制更新
     *@return
     */
    public String debitMappingCheck(String offset, boolean isForceUpdate) throws BOSException
    {
        try {
            return getController().debitMappingCheck(getContext(), offset, isForceUpdate);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}