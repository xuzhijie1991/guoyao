package com.kingdee.eas.custom;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class DisCheckFacade extends AbstractBizCtrl implements IDisCheckFacade
{
    public DisCheckFacade()
    {
        super();
        registerInterface(IDisCheckFacade.class, this);
    }
    public DisCheckFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IDisCheckFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("C5E7B7D9");
    }
    private DisCheckFacadeController getController() throws BOSException
    {
        return (DisCheckFacadeController)getBizController();
    }
    /**
     *process-User defined method
     */
    public void process() throws BOSException, EASBizException
    {
        try {
            getController().process(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}