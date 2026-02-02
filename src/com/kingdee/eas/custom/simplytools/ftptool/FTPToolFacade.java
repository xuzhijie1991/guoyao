package com.kingdee.eas.custom.simplytools.ftptool;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import com.kingdee.eas.custom.simplytools.ftptool.*;
import com.kingdee.bos.framework.*;
import com.kingdee.bos.util.*;

public class FTPToolFacade extends AbstractBizCtrl implements IFTPToolFacade
{
    public FTPToolFacade()
    {
        super();
        registerInterface(IFTPToolFacade.class, this);
    }
    public FTPToolFacade(Context ctx)
    {
        super(ctx);
        registerInterface(IFTPToolFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("9C0A4FEF");
    }
    private FTPToolFacadeController getController() throws BOSException
    {
        return (FTPToolFacadeController)getBizController();
    }
    /**
     *ÖØÃüÃû-User defined method
     */
    public void renameFile() throws BOSException
    {
        try {
            getController().renameFile(getContext());
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}