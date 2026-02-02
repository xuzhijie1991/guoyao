package com.kingdee.eas.custom.budgetmanaement.backfacade;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.custom.budgetmanaement.backfacade.*;
import com.kingdee.bos.util.*;

public class budgetMidDataFacade extends AbstractBizCtrl implements IbudgetMidDataFacade
{
    public budgetMidDataFacade()
    {
        super();
        registerInterface(IbudgetMidDataFacade.class, this);
    }
    public budgetMidDataFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IbudgetMidDataFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("6E65EFE9");
    }
    private budgetMidDataFacadeController getController() throws BOSException
    {
        return (budgetMidDataFacadeController)getBizController();
    }
    /**
     *收入检查-User defined method
     */
    public void incomeChecker() throws BOSException
    {
        try {
            getController().incomeChecker(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *清理日分布-User defined method
     */
    public void incomeHandle() throws BOSException
    {
        try {
            getController().incomeHandle(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}