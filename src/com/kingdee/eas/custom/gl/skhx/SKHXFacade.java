package com.kingdee.eas.custom.gl.skhx;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.eas.custom.gl.skhx.*;
import com.kingdee.bos.BOSException;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class SKHXFacade extends AbstractBizCtrl implements ISKHXFacade
{
    public SKHXFacade()
    {
        super();
        registerInterface(ISKHXFacade.class, this);
    }
    public SKHXFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ISKHXFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("9E608F57");
    }
    private SKHXFacadeController getController() throws BOSException
    {
        return (SKHXFacadeController)getBizController();
    }
    /**
     *收款核销预制证-User defined method
     */
    public void skhx() throws BOSException
    {
        try {
            getController().skhx(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}