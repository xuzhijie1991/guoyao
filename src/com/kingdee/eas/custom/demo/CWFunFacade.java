package com.kingdee.eas.custom.demo;

import com.kingdee.bos.framework.ejb.EJBRemoteException;
import com.kingdee.bos.util.BOSObjectType;
import java.rmi.RemoteException;
import com.kingdee.bos.framework.AbstractBizCtrl;
import com.kingdee.bos.orm.template.ORMObject;

import com.kingdee.bos.Context;
import com.kingdee.bos.BOSException;
import java.lang.String;
import com.kingdee.eas.custom.demo.app.*;
import com.kingdee.bos.framework.*;
import com.kingdee.eas.common.EASBizException;
import com.kingdee.bos.util.*;

public class CWFunFacade extends AbstractBizCtrl implements ICWFunFacade
{
    public CWFunFacade()
    {
        super();
        registerInterface(ICWFunFacade.class, this);
    }
    public CWFunFacade(Context ctx)
    {
        super(ctx);
        registerInterface(ICWFunFacade.class, this);
    }
    public BOSObjectType getType()
    {
        return new BOSObjectType("39794285");
    }
    private CWFunFacadeController getController() throws BOSException
    {
        return (CWFunFacadeController)getBizController();
    }
    /**
     *功能1-User defined method
     *@param sourceSys 来源系统
     *@param params 参数
     *@return
     */
    public String fun1(String sourceSys, String params) throws BOSException, EASBizException
    {
        try {
            return getController().fun1(getContext(), sourceSys, params);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
    /**
     *功能2-User defined method
     *@param sourceSys 来源系统
     *@param params 参数
     *@return
     */
    public String fun2(String sourceSys, String params) throws BOSException, EASBizException
    {
        try {
            return getController().fun2(getContext(), sourceSys, params);
        }
        catch(RemoteException err) {
            throw new EJBRemoteException(err);
        }
    }
}